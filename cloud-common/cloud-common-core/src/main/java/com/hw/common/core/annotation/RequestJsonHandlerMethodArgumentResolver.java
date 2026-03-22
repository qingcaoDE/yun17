package com.hw.common.core.annotation;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.core.MethodParameter;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @Description (实现HandlerMethodArgumentResolver自定义注解接受参数)
 * @Author hewen
 * @Date 2022/11/22 13:43
 */
public class RequestJsonHandlerMethodArgumentResolver implements HandlerMethodArgumentResolver {

	private static final String JSON_BODY_ATTRIBUTE = "JSON_REQUEST_BODY";

	private final boolean useDefaultResolution;

	public RequestJsonHandlerMethodArgumentResolver() {
		this.useDefaultResolution = false;
	}

	@Override
	public boolean supportsParameter(MethodParameter parameter) {
		Class<?> paramType = parameter.getParameterType();
		if (parameter.hasParameterAnnotation(RequestJson.class)) {
			return true;
		} else {
			if (parameter.hasParameterAnnotation(RequestPart.class)) {
				return false;
			} else if (MultipartFile.class.equals(paramType) || "javax.servlet.http.Part".equals(paramType.getName())) {
				return true;
			} else {
				return this.useDefaultResolution && BeanUtils.isSimpleProperty(paramType);
			}
		}
	}

	@Override
	public Object resolveArgument(MethodParameter parameter, ModelAndViewContainer mavContainer, NativeWebRequest webRequest, WebDataBinderFactory binderFactory) throws Exception {
		HttpServletRequest servletRequest = webRequest.getNativeRequest(HttpServletRequest.class);
		if (servletRequest == null) {
			throw new IllegalArgumentException("当前请求不合法");
		}
		if ("application/json".equals(servletRequest.getContentType())
				|| "application/json; charset=utf-8".equalsIgnoreCase(servletRequest.getContentType())
				|| "application/json;charset=utf-8".equalsIgnoreCase(servletRequest.getContentType())) {
			return bindRequestParameters(parameter, mavContainer, webRequest, binderFactory);
		}else{
			throw new IllegalArgumentException("请使用json传参");
		}
	}

	/**
	 * 解析json
	 */
	private Object bindRequestParameters(MethodParameter parameter, ModelAndViewContainer mavContainer, NativeWebRequest webRequest, WebDataBinderFactory binderFactory) throws Exception {
		HttpServletRequest servletRequest = webRequest.getNativeRequest(HttpServletRequest.class);
		// 有就直接获取
		String jsonBody = (String) webRequest.getAttribute(JSON_BODY_ATTRIBUTE, NativeWebRequest.SCOPE_REQUEST);
		// 没有就从请求中读取
		if (StringUtils.isBlank(jsonBody)) {
			try {
				jsonBody = IOUtils.toString(servletRequest.getReader());
				webRequest.setAttribute(JSON_BODY_ATTRIBUTE, jsonBody, NativeWebRequest.SCOPE_REQUEST);
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}
		JSONObject jsonObject = JSON.parseObject(jsonBody);
		// 根据@RequestJson注解value作为json解析的key
		RequestJson parameterAnnotation = parameter.getParameterAnnotation(RequestJson.class);
		//注解的value是JSON的key
		String key = parameterAnnotation.value();
		Object value = null;
		// 如果@RequestJson注解没有设置value，则取参数名FrameworkServlet作为json解析的key
		if (StringUtils.isNotEmpty(key)) {
			value = jsonObject.get(key);
			if (value instanceof List<?> list) {
				if (parameterAnnotation.required()) {
					if (list.size() < parameterAnnotation.needLength()) {
						throw new IllegalArgumentException(String.format("所需参数 %s 最少需要输入一个数据", key));
					}
				}
			}
			// 如果设置了value但是解析不到，报错
			if (value == null) {
				if (parameterAnnotation.required()) {
					throw new IllegalArgumentException(String.format("所需参数 %s 不存在", key));
				} else {
					//如果是基本类型，直接给默认值，如果不是，继续做解析
					Class<?> parameterType = parameter.getParameterType();
					if (isBaseType(parameterType)) {
						if (isBooleanType(parameterType)) {
							value = false;
						} else if (isStringDataTypes(parameterType)) {
							value = "";
						} else {
							assertionSize(parameterAnnotation, value, key);
							value = 0;
						}
					}
				}
			}
		} else {
			// 注解为设置value则用参数名当做json的key
			key = parameter.getParameterName();
			if (jsonObject != null) {
				value = jsonObject.get(key);
			}
			parameter = parameter.nestedIfOptional();
			if (value instanceof List<?> list) {
				if (parameterAnnotation.required()) {
					if (list.size() < parameterAnnotation.needLength()) {
						throw new IllegalArgumentException(String.format("所需参数 %s 最少需要输入一个数据", key));
					}
				}
			}
			if (value == null) {
				if (parameterAnnotation.required()) {
					throw new IllegalArgumentException(String.format("所需参数 %s 不存在", key));
				} else {
					//如果是基本类型，直接给默认值，如果不是，继续做解析
					Class<?> parameterType = parameter.getParameterType();
					if (isBaseType(parameterType)) {
						if (isBooleanType(parameterType)) {
							value = false;
						} else {
							assertionSize(parameterAnnotation, value, key);
							value = 0;
						}
					}
				}
			}
		}
		Class<?> parameterType = parameter.getParameterType();
		// 通过注解的value或者参数名解析，能拿到value进行解析
		if (value != null) {
			if (isBasicDataTypes(parameterType) || isStringDataTypes(parameterType)) {
				//包装类型在一致的情况下可以直接返回，否则需要转换
				if (value.getClass() == parameterType) {
					if (NumberUtils.isParsable(value.toString())) {
						assertionSize(parameterAnnotation, value, key);
					}
					return value;
				} else {
					if (isBasicDataTypes(parameterType)) {
						if (parameterType.equals(Byte.class)) {
							String s = value.toString();
							if (NumberUtils.isCreatable(s)) {
								assertionSize(parameterAnnotation, value, key);
								return Byte.valueOf(s);
							} else {
								throw new IllegalArgumentException(String.format("所需参数 %s 需要数值类型", key));
							}
						}
						if (parameterType.equals(Short.class)) {
							String s = value.toString();
							if (NumberUtils.isCreatable(s)) {
								assertionSize(parameterAnnotation, value, key);
								return Short.valueOf(value.toString());
							} else {
								throw new IllegalArgumentException(String.format("所需参数 %s 需要数值类型", key));
							}
						}
						if (parameterType.equals(Integer.class)) {
							String s = value.toString();
							if (NumberUtils.isCreatable(s)) {
								assertionSize(parameterAnnotation, value, key);
								return Integer.valueOf(value.toString());
							} else {
								throw new IllegalArgumentException(String.format("所需参数 %s 需要数值类型", key));
							}
						}
						if (parameterType.equals(Long.class)) {
							String s = value.toString();
							if (NumberUtils.isCreatable(s)) {
								assertionSize(parameterAnnotation, value, key);
								return Long.valueOf(value.toString());
							} else {
								throw new IllegalArgumentException(String.format("所需参数 %s 需要数值类型", key));
							}
						}
						if (parameterType.equals(Float.class)) {
							String s = value.toString();
							if (NumberUtils.isCreatable(s)) {
								assertionSize(parameterAnnotation, value, key);
								return Float.valueOf(value.toString());
							} else {
								throw new IllegalArgumentException(String.format("所需参数 %s 需要数值类型", key));
							}
						}
						if (parameterType.equals(Double.class)) {
							String s = value.toString();
							if (NumberUtils.isCreatable(s)) {
								assertionSize(parameterAnnotation, value, key);
								return Double.valueOf(value.toString());
							} else {
								throw new IllegalArgumentException(String.format("所需参数 %s 需要数值类型", key));
							}
						}
						if (parameterType.equals(Boolean.class)) {
							return Boolean.valueOf(value.toString());
						}
						if (parameterType.equals(Character.class)) {
							return value;
						}
						throw new IllegalArgumentException(String.format("所需参数 %s 的类型不正确", key));
					}
					if (isStringDataTypes(parameterType)) {
						return value.toString();
					}
				}
			}
			//json对象
			if (isJSONObjectTypes(parameterType)) {
				//注意 它不是真正的object
				return Class.forName(parameter.getGenericParameterType().getTypeName()).cast(value);
//                    return JSON.parseObject(value.toString(), Class.forName(parameter.getGenericParameterType().getTypeName()));
			}
			//如果是数组
			if (parameterType == List.class) {
				ParameterizedType genericParameterType = (ParameterizedType) parameter.getGenericParameterType();
				Type[] actualTypeArguments = genericParameterType.getActualTypeArguments();
				String typeName1 = actualTypeArguments[0].getTypeName();
				JSONArray array = JSONArray.parseArray(value.toString());
				if (array.get(0) instanceof JSONObject) {
					List<Object> list = new ArrayList<>();
					for (Object o : array) {
						//注意 它不是真正的object
						Object cast = JSON.parseObject(o.toString(), Class.forName(typeName1));
						list.add(cast);
					}
					return list;
				}
			}
			return JSON.parseObject(value.toString(), parameterType);
		}

		// 解析不到则将整个json串解析为当前参数类型
		if (isBasicDataTypes(parameterType) || isStringDataTypes(parameterType) || isJSONObjectTypes(parameterType)) {
			if (parameterAnnotation.required()) {
				throw new IllegalArgumentException(String.format("所需参数 %s 不存在", key));
			} else {
				return null;
			}
		}
		// 非基本类型，允许解析，将外层属性解析
		Object result = JSON.parseObject(jsonObject.toString(), parameterType);
		// 如果非必要参数直接返回，否则如果没有一个属性有值则报错
		if (!parameterAnnotation.required()) {
			return result;
		} else {
			boolean haveValue = false;
			Field[] declaredFields = parameterType.getDeclaredFields();
			for (Field field : declaredFields) {
				field.setAccessible(true);
				if (field.get(result) != null) {
					haveValue = true;
					break;
				}
			}
			if (!haveValue) {
				throw new IllegalArgumentException(String.format("所需参数 %s 不存在", key));
			}
			return result;
		}

	}

	/**
	 * 断言数值大小
	 */
	private void assertionSize(RequestJson parameterAnnotation, Object value, String key) {
		int minValue = parameterAnnotation.min();
		int maxValue = parameterAnnotation.max();
		boolean hasMinValue = minValue != Integer.MIN_VALUE;
		boolean hasMaxValue = maxValue != Integer.MIN_VALUE;
		if (!hasMinValue && !hasMaxValue) {
			return;
		}
		double number = Double.parseDouble(value.toString());
		if (hasMinValue && hasMaxValue) {
			if (number < minValue || number > maxValue) {
				throw new IllegalArgumentException(String.format("所需参数 %s 范围不在 %d - %d 之间", key, minValue, maxValue));
			}
		} else if (hasMinValue) {
			if (number < minValue) {
				throw new IllegalArgumentException(String.format("所需参数 %s 的最小值为 %d", key, minValue));
			}
		} else {
			if (number > maxValue) {
				throw new IllegalArgumentException(String.format("所需参数 %s 的最大值为 %d", key, maxValue));
			}
		}
	}

	private boolean isBaseType(Class<?> clazz) {
		String name = clazz.getName();
		Set<String> baseTypes = new HashSet<>();
		baseTypes.add("byte");
		baseTypes.add("short");
		baseTypes.add("int");
		baseTypes.add("long");
		baseTypes.add("float");
		baseTypes.add("double");
		baseTypes.add("boolean");
		baseTypes.add("char");
		return baseTypes.contains(name);
	}

	private boolean isBooleanType(Class<?> clazz) {
		String name = clazz.getName();
		Set<String> baseTypes = new HashSet<>();
		baseTypes.add("boolean");
		return baseTypes.contains(name);
	}

	private boolean isBooleanDataTypes(Class<?> clazz) {
		Set<Class<?>> classSet = new HashSet<>();
		classSet.add(Boolean.class);
		return classSet.contains(clazz);
	}

	private boolean isStringDataTypes(Class<?> clazz) {
		Set<Class<?>> classSet = new HashSet<>();
		classSet.add(String.class);
		return classSet.contains(clazz);
	}

	private boolean isBasicDataTypes(Class<?> clazz) {
		Set<Class<?>> classSet = new HashSet<>();
		classSet.add(Byte.class);
		classSet.add(Short.class);
		classSet.add(Integer.class);
		classSet.add(Long.class);
		classSet.add(Float.class);
		classSet.add(Double.class);
		classSet.add(Boolean.class);
		classSet.add(Character.class);
		return classSet.contains(clazz);
	}

	/**
	 * json对象
	 * @param clazz
	 * @return
	 */
	private boolean isJSONObjectTypes(Class<?> clazz) {
		Set<Class<?>> classSet = new HashSet<>();
		classSet.add(JSONObject.class);
		return classSet.contains(clazz);
	}

}
