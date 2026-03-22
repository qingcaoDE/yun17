package com.hw.common.core.configure;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.support.config.FastJsonConfig;
import com.alibaba.fastjson2.support.spring6.http.converter.FastJsonHttpMessageConverter;
import com.hw.common.core.annotation.RequestJsonHandlerMethodArgumentResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Configuration
@EnableWebMvc
public class SpringMvcConfig implements WebMvcConfigurer {

	@Override
	public void addCorsMappings(CorsRegistry registry) {
		registry.addMapping("/**")
				.allowedOriginPatterns("*")
				//rest集中请求方式
				.allowedMethods("GET", "POST", "PUT", "DELETE")
				.allowCredentials(true).maxAge(3600);
	}

	@Override
	public void addArgumentResolvers(List<HandlerMethodArgumentResolver> argumentResolvers) {
		argumentResolvers.add(new RequestJsonHandlerMethodArgumentResolver());
	}

	@Bean
	public HttpMessageConverter<String> responseBodyConverter() {
		return new StringHttpMessageConverter(StandardCharsets.UTF_8);
	}

//	@Override
//	public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
//		converters.add(0, mappingJackson2HttpMessageConverter());
//	}

//	/**
//	 * 配置转换器
//	 * @return
//	 */
//	public MappingJackson2HttpMessageConverter mappingJackson2HttpMessageConverter() {
//		MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
//		converter.setObjectMapper(getObjectMapper());
//		return converter;
//	}

//	private ObjectMapper getObjectMapper() {
//		ObjectMapper objectMapper = new ObjectMapper();
//		// 指定时区
//		objectMapper.setTimeZone(TimeZone.getTimeZone("GMT+8:00"));
//		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
//		// 日期类型字符串处理
//		objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
//		// 忽略未知属性
//		objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//		//不显示为null的字段
////		objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
//		// Java8日期处理
//		JavaTimeModule javaTimeModule = new JavaTimeModule();
//		javaTimeModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
//		javaTimeModule.addSerializer(LocalDate.class, new LocalDateSerializer(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
//		javaTimeModule.addSerializer(LocalTime.class, new LocalTimeSerializer(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
//		javaTimeModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
//		javaTimeModule.addDeserializer(LocalDate.class, new LocalDateDeserializer(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
//		javaTimeModule.addDeserializer(LocalTime.class, new LocalTimeDeserializer(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
//		objectMapper.registerModule(javaTimeModule);
//		//将Long序列成String
////		SimpleModule simpleModule = new SimpleModule();
////		simpleModule.addSerializer(Long.class, ToStringSerializer.instance);
////		simpleModule.addSerializer(Long.TYPE, ToStringSerializer.instance);
////		objectMapper.registerModule(simpleModule);
//		return objectMapper;
//	}

	/**
	 * 配置fastjson输出格式
	 * JSONField注解失效解决方案，jackson 换成 fastjson2.x
	 * 去除 @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	 * 换成 @JSONField(format = "yyyy-MM-dd")
	 **/
	@Override
	public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
		// 清除默认 json 转换器
//		converters.removeIf(converter -> converter instanceof MappingJackson2HttpMessageConverter);
		// 配置 fastjson2.x 转换器
		FastJsonConfig config = new FastJsonConfig();
		config.setDateFormat("yyyy-MM-dd HH:mm:ss");
		config.setCharset(StandardCharsets.UTF_8);
		config.setReaderFeatures(
				JSONReader.Feature.FieldBased
				, JSONReader.Feature.TrimString
		);
		config.setWriterFeatures(
				//json格式化
//				JSONWriter.Feature.PrettyFormat,
				//这个是一个保护措施，是为了防止序列化有循环引用对象消耗过大资源的保护措施。
				JSONWriter.Feature.LargeObject
				//输出map中value为null的数据
				, JSONWriter.Feature.WriteMapNullValue
				//序列化BigDecimal使用toPlainString，避免科学计数法
				, JSONWriter.Feature.WriteBigDecimalAsPlain
				//将Boolean类型字段的空值序列化输出为false
				, JSONWriter.Feature.WriteNullBooleanAsFalse
				// 将List类型字段的空值序列化输出为空数组"[]"
				, JSONWriter.Feature.WriteNullListAsEmpty
				//输出number 为 0
				, JSONWriter.Feature.WriteNullNumberAsZero
				//输出字符串 为 ""
				, JSONWriter.Feature.WriteNullStringAsEmpty
				, JSONWriter.Feature.FieldBased
				// 序列化enum使用name
				,JSONWriter.Feature.WriteEnumsUsingName
				// 兼容IE6
				,JSONWriter.Feature.BrowserCompatible
				// 将Long序列化为String
				,JSONWriter.Feature.WriteLongAsString
				// 浏览器安全，将会’<’ ‘>’ ‘(’ ')'字符做转义输出
				,JSONWriter.Feature.BrowserSecure
		);
		// 2. 添加fastjson转换器
		FastJsonHttpMessageConverter converter = new FastJsonHttpMessageConverter();
		List<MediaType> supportedMediaTypes = new ArrayList<>();
		// 3. 添加支持的媒体类型
		supportedMediaTypes.add(MediaType.APPLICATION_JSON);
		supportedMediaTypes.add(MediaType.APPLICATION_ATOM_XML);
		supportedMediaTypes.add(MediaType.APPLICATION_FORM_URLENCODED);
		supportedMediaTypes.add(MediaType.APPLICATION_OCTET_STREAM);
		supportedMediaTypes.add(MediaType.APPLICATION_PDF);
		supportedMediaTypes.add(MediaType.APPLICATION_RSS_XML);
		supportedMediaTypes.add(MediaType.APPLICATION_XHTML_XML);
		supportedMediaTypes.add(MediaType.APPLICATION_XML);
		supportedMediaTypes.add(MediaType.IMAGE_GIF);
		supportedMediaTypes.add(MediaType.IMAGE_JPEG);
		supportedMediaTypes.add(MediaType.IMAGE_PNG);
		supportedMediaTypes.add(MediaType.TEXT_EVENT_STREAM);
		supportedMediaTypes.add(MediaType.TEXT_HTML);
		supportedMediaTypes.add(MediaType.TEXT_MARKDOWN);
		supportedMediaTypes.add(MediaType.TEXT_PLAIN);
		supportedMediaTypes.add(MediaType.TEXT_XML);
		converter.setSupportedMediaTypes(supportedMediaTypes);
		//4 将convert添加到converters
		converter.setFastJsonConfig(config);
		converter.setDefaultCharset(StandardCharsets.UTF_8);
		converters.add(0, converter);
	}

//	//视图
//	@Override
//	public void configureViewResolvers(ViewResolverRegistry registry) {
//		FastJsonJsonView fastJsonJsonView = new FastJsonJsonView();
//		//自定义配置...
//		//FastJsonConfig config = new FastJsonConfig();
//		//config.set...
//		//fastJsonJsonView.setFastJsonConfig(config);
//		registry.enableContentNegotiation(fastJsonJsonView);
//	}

}