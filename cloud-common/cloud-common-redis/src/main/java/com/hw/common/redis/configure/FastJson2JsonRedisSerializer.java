package com.hw.common.redis.configure;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.filter.Filter;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;
import org.springframework.util.Assert;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * @Description (Redis使用FastJson2序列化)
 * @PackageName com.hw.common.redis.configure
 * @Classname FastJson2JsonRedisSerializer
 * @Author hewen
 * @Date 2022/12/9 15:03
 */
public class FastJson2JsonRedisSerializer<T> implements RedisSerializer<T> {

	//参考文档 https://github.com/alibaba/fastjson2/wiki/fastjson2_autotype_cn
	public static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;

	private Class<T> clazz;

	//配置SafeMode是完全禁用autotype功能
	//JVM启动参数配置
	//-Dfastjson2.parser.safeMode=true

	//当打开AutoTypeSupport，
	// 虽然内置了一个比较广泛的黑名单，但仍然是不够安全的。
	// 下面有一种办法是控制当前调用的AutoType支持范围，避免全局打开，这个更安全。
	static final Filter autoTypeFilter = JSONReader.autoTypeFilter(
			// 按需加上需要支持自动类型的类名前缀，范围越小越安全
			"com.hw"
	);

	public FastJson2JsonRedisSerializer(Class<T> clazz) {
		super();
		this.clazz = clazz;
	}

	@Override
	public byte[] serialize(T t) throws SerializationException {
		if (t == null) {
			return new byte[0];
		}
		return JSON.toJSONString(t, JSONWriter.Feature.WriteClassName,
						JSONWriter.Feature.FieldBased,
						JSONWriter.Feature.WriteBigDecimalAsPlain,
						JSONWriter.Feature.WriteNameAsSymbol,
						JSONWriter.Feature.WriteLongAsString,
						JSONWriter.Feature.LargeObject
				)
				.getBytes(DEFAULT_CHARSET);
	}

	@Override
	public T deserialize(byte[] bytes) throws SerializationException {
		if (bytes == null || bytes.length <= 0) {
			return null;
		}
		String str = new String(bytes, DEFAULT_CHARSET);
		return JSON.parseObject(str, clazz, autoTypeFilter,
				JSONReader.Feature.FieldBased
		);
	}

	public void setObjectMapper(ObjectMapper objectMapper) {
		Assert.notNull(objectMapper, "'objectMapper' must not be null");
	}

	protected JavaType getJavaType(Class<?> clazz) {
		return TypeFactory.defaultInstance().constructType(clazz);
	}

}
