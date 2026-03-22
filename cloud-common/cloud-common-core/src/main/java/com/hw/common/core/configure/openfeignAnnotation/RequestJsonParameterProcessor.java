package com.hw.common.core.configure.openfeignAnnotation;

import com.hw.common.core.annotation.RequestJson;
import feign.MethodMetadata;
import org.springframework.cloud.openfeign.AnnotatedParameterProcessor;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

import static feign.Util.emptyToNull;

/**
 * @Description openfeign自定义注解
 * @PackageName com.hw.core.configure.openfeignAnnotation
 * @Classname RequestJsonParameterProcessor
 * @Author hewen
 * @Date 2023/7/27 17:40
 */
public class RequestJsonParameterProcessor implements AnnotatedParameterProcessor {

	private static final Class<RequestJson> ANNOTATION = RequestJson.class;

	@Override
	public Class<? extends Annotation> getAnnotationType() {
		return ANNOTATION;
	}

	@Override
	public boolean processArgument(AnnotatedParameterContext context, Annotation annotation, Method method) {
		RequestJson formParam = ANNOTATION.cast(annotation);
		String name = formParam.value();
		if (emptyToNull(name) != null) {
			context.setParameterName(name);
			MethodMetadata data = context.getMethodMetadata();
			data.formParams().add(name);
		}
		return true;
	}

//	@Override
//	public boolean processArgument(AnnotatedParameterContext context, Annotation annotation, Method method) {
//		MethodMetadata data = context.getMethodMetadata();
//		String name = ANNOTATION.cast(annotation).value();
//		Util.checkState(emptyToNull(name) != null, "RequestJson annotation was empty on param %s.", new Object[]{context.getParameterIndex()});
//		context.setParameterName(name);
//		data.indexToExpander().put(context.getParameterIndex(), this::expandMap);
//		return true;
//	}
//
//	private String expandMap(Object object) {
//		String encode = null;
//		try {
//			encode = URLEncoder.encode(URLEncoder.encode(object.toString(), "UTF-8"), "UTF-8");
//		} catch (UnsupportedEncodingException e) {
//			e.printStackTrace();
//		}
//		return encode;
//	}

}


