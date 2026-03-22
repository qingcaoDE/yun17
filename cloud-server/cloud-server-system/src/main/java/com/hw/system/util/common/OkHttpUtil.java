package com.hw.system.util.common;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;

import java.io.UnsupportedEncodingException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * @Description okHttp工具类
 * @PackageName com.hw.core.utils.http
 * @Classname OkHttpUtil
 * @Author hewen
 * @Date 2023/10/19 9:35
 */
@Slf4j
public class OkHttpUtil {

	private static final MediaType JSON_TYPE = MediaType.parse("application/json; charset=utf-8");

	private static final Integer STATUS_200 = 200;

	private static final String CODING = "UTF-8";

	/**
	 * @Description 组装参数
	 * @Date 2023/10/19 10:02
	 * @param params
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public static String getParams(Map<String, Object> params) throws UnsupportedEncodingException {
		StringBuilder sb = new StringBuilder();
		int i = 0;
		if (params != null && params.size() > 0) {
			for (Map.Entry<String, Object> item : params.entrySet()) {
				Object value = item.getValue();
				if (value != null) {
					if (i != 0) {
						sb.append("&");
					}
					sb.append(item.getKey());
					sb.append("=");
					sb.append(URLEncoder.encode(value.toString(), CODING));
					i++;
				}
			}
			return sb.toString();
		} else {
			return "";
		}
	}

	/**
	 * @Description 绑定header信息
	 * @Date 2023/10/19 10:03
	 * @param headersParams
	 * @Return okhttp3.Headers
	 * @Throws
	 * @Author hewen
	 */
	public static Headers setHeaders(Map<String, String> headersParams) {
		Headers headers;
		Headers.Builder builder = new okhttp3.Headers.Builder();
		if (headersParams != null && headersParams.size() > 0) {
			Iterator<String> iterator = headersParams.keySet().iterator();
			String key;
			while (iterator.hasNext()) {
				key = iterator.next();
				builder.add(key, headersParams.get(key));
			}
		}
		headers = builder.build();
		return headers;
	}

	/**
	 * @Description get请求
	 * @Date 2023/10/19 10:03
	 * @param url
	 * @param params
	 * @param headMap
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public static String httpGet(String url, Map<String, Object> params, Map<String, String> headMap) {
		// 设置HTTP请求参数
		String result = null;
		try {
			url += "?";
			url += getParams(params);
			Headers setHeaders = setHeaders(headMap);
			OkHttpClient okHttpClient = new OkHttpClient();
			Request request = new Request.Builder().url(url).headers(setHeaders).build();
			Call call = okHttpClient.newCall(request);
			Response response = call.execute();
			if (response.code() == STATUS_200) {
				String string = Objects.requireNonNull(response.body()).string();
				result = String.valueOf(JSON.parse(string));
			} else {
				return null;
			}
		} catch (SocketTimeoutException exception) {
			log.info(url + "连接超时");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	/**
	 * @Description post请求，入参方式为form-data 抛出异常
	 * @Date 2023/10/19 10:03
	 * @param url
	 * @param paramsMap
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public static String postThrows(String url, Map<String, String> paramsMap) throws Exception {
		String result = null;
		OkHttpClient client = new OkHttpClient.Builder()
				.connectTimeout(10, TimeUnit.SECONDS)
				.readTimeout(10, TimeUnit.SECONDS)
				.build();
		FormBody.Builder builder = new FormBody.Builder();
		paramsMap.forEach(builder::add);
		FormBody formBody = builder.build();
		Request request = new Request
				.Builder()
				.post(formBody)
				.url(url)
				.build();
		Response response = client.newCall(request).execute();
		ResponseBody body = response.body();
		if (body != null) {
			result = body.string();
		}
		return result;
	}

	/**
	 * @Description post请求，入参方式为form-data
	 * @Date 2023/10/19 10:03
	 * @param url
	 * @param paramsMap
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public static String post(String url, Map<String, String> paramsMap) {
		String result = null;
		OkHttpClient client = new OkHttpClient.Builder()
				.connectTimeout(60, TimeUnit.SECONDS)
				.readTimeout(60, TimeUnit.SECONDS)
				.build();
		FormBody.Builder builder = new FormBody.Builder();
		paramsMap.forEach(builder::add);
		FormBody formBody = builder.build();
		Request request = new Request
				.Builder()
				.post(formBody)
				.url(url)
				.build();
		try {
			Response response = client.newCall(request).execute();
			ResponseBody body = response.body();
			if (body != null) {
				result = body.string();
			}
		} catch (Exception e) {
			log.error("okHttp错误：" + e);
		}
		return result;
	}

	/**
	 * @Description post请求方式，入参方式为json
	 * @Date 2023/10/19 10:03
	 * @param url
	 * @param json
	 * @Return java.lang.String
	 * @Throws
	 * @Author hewen
	 */
	public static String post(String url, JSONObject json) {
		String result = null;
		//申明给服务端传递一个json串
		//创建一个OkHttpClient对象
		OkHttpClient okHttpClient = new OkHttpClient();
		RequestBody requestBody = RequestBody.create(String.valueOf(json), JSON_TYPE);
		//创建一个请求对象
		Request request = new Request.Builder()
				.url(url)
				.post(requestBody)
				.build();

		try {
			Response response = okHttpClient.newCall(request).execute();
			ResponseBody body = response.body();
			if (body != null) {
				result = body.string();
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("错误：" + e);
		}

		return result;
	}

}
