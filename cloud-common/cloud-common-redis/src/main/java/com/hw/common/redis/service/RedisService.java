package com.hw.common.redis.service;

import com.alibaba.fastjson2.JSON;
import com.google.common.base.Preconditions;
import com.hw.common.redis.utils.BloomFilterHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.geo.*;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.*;
import org.springframework.data.redis.core.types.Expiration;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/**
 * @Description (spring redis 工具类)
 * @PackageName com.hw.common.redis.configure
 * @Classname RedisService
 * @Author hewen
 * @Date 2022/12/9 15:03
 */
@Slf4j
@Component
@SuppressWarnings({"unchecked", "rawtypes", "unused"})
public class RedisService {

	private static final long ONE_DATE = 86400000; // 一天的时间差

	private static final long ONE_HOUR = 3600000; // 一小时的时间差

	private static final long ONE_MINUTE = 60000; // 一分钟的时间差

	private final static String LOCK_PREFIX = "LOCK_";

	private static final String DELIMITER = "|";

	private static final ScheduledExecutorService EXECUTOR_SERVICE = Executors.newScheduledThreadPool(10);

	public final RedisTemplate redisTemplate;

	@Autowired
	public RedisService(RedisTemplate redisTemplate) {
		this.redisTemplate = redisTemplate;
	}

	/**
	 * 缓存基本的对象，Integer、String、实体类等
	 * @param key 缓存的键值
	 * @param value 缓存的值
	 */
	public <T> void setCacheObject(final String key, final T value) {
		redisTemplate.opsForValue().set(key, value);
	}

	/**
	 * 缓存基本的对象，Integer、String、实体类等
	 * @param key 缓存的键值
	 * @param value 缓存的值
	 * @param timeout 时间
	 * @param timeUnit 时间颗粒度
	 */
	public <T> void setCacheObject(final String key, final T value, final Long timeout, final TimeUnit timeUnit) {
		redisTemplate.opsForValue().set(key, value, timeout, timeUnit);
	}

	/**
	 * 缓存基本的对象，Integer、String、实体类等
	 * @param key 缓存的键值
	 * @param value 缓存的值
	 * @param timeout 时间
	 */
	public <T> void setCacheObject(final String key, final T value, final Long timeout) {
		redisTemplate.opsForValue().set(key, value, timeout, TimeUnit.SECONDS);
	}

	/**
	 * 设置有效时间
	 * @param key Redis键
	 * @param timeout 超时时间
	 * @return true=设置成功；false=设置失败
	 */
	public boolean expire(final String key, final long timeout) {
		return expire(key, timeout, TimeUnit.SECONDS);
	}

	/**
	 * 设置有效时间
	 * @param key Redis键
	 * @param timeout 超时时间
	 * @param unit 时间单位
	 * @return true=设置成功；false=设置失败
	 */
	public boolean expire(final String key, final long timeout, final TimeUnit unit) {
		return redisTemplate.expire(key, timeout, unit);
	}

	/**
	 * 获得缓存的基本对象。
	 * @param key 缓存键值
	 * @return 缓存键值对应的数据
	 */
	public <T> T getCacheObject(final String key) {
		ValueOperations<String, T> operation = redisTemplate.opsForValue();
		return operation.get(key);
	}

	/**
	 * 删除单个对象
	 * @param key
	 */
	public boolean deleteObject(final String key) {
		return redisTemplate.delete(key);
	}

	/**
	 * 删除集合对象
	 * @param collection 多个对象
	 * @return
	 */
	public long deleteObject(final Collection collection) {
		return redisTemplate.delete(collection);
	}

	/**
	 * 缓存List数据
	 * @param key 缓存的键值
	 * @param dataList 待缓存的List数据
	 * @return 缓存的对象
	 */
	public <T> long setCacheList(final String key, final List<T> dataList) {
		Long count = redisTemplate.opsForList().rightPushAll(key, dataList);
		return count == null ? 0 : count;
	}

	/**
	 * 获得缓存的list对象
	 * @param key 缓存的键值
	 * @return 缓存键值对应的数据
	 */
	public <T> List<T> getCacheList(final String key) {
		return redisTemplate.opsForList().range(key, 0, -1);
	}

	/**
	 * 缓存Set
	 * @param key 缓存键值
	 * @param dataSet 缓存的数据
	 * @return 缓存数据的对象
	 */
	public <T> BoundSetOperations<String, T> setCacheSet(final String key, final Set<T> dataSet) {
		BoundSetOperations<String, T> setOperation = redisTemplate.boundSetOps(key);
		for (T t : dataSet) {
			setOperation.add(t);
		}
		return setOperation;
	}

	/**
	 * 获得缓存的set
	 * @param key
	 * @return
	 */
	public <T> Set<T> getCacheSet(final String key) {
		return redisTemplate.opsForSet().members(key);
	}

	/**
	 * 缓存Map
	 * @param key
	 * @param dataMap
	 */
	public <T> void setCacheMap(final String key, final Map<String, T> dataMap) {
		if (dataMap != null) {
			redisTemplate.opsForHash().putAll(key, dataMap);
		}
	}

	/**
	 * 获得缓存的Map
	 * @param key
	 * @return
	 */
	public <T> Map<String, T> getCacheMap(final String key) {
		return redisTemplate.opsForHash().entries(key);
	}

	/**
	 * 往Hash中存入数据
	 * @param key Redis键
	 * @param hKey Hash键
	 * @param value 值
	 */
	public <T> void setCacheMapValue(final String key, final String hKey, final T value) {
		redisTemplate.opsForHash().put(key, hKey, value);
	}

	/**
	 * 获取Hash中的数据
	 * @param key Redis键
	 * @param hKey Hash键
	 * @return Hash中的对象
	 */
	public <T> T getCacheMapValue(final String key, final String hKey) {
		HashOperations<String, String, T> opsForHash = redisTemplate.opsForHash();
		return opsForHash.get(key, hKey);
	}

	/**
	 * 获取多个Hash中的数据
	 * @param key Redis键
	 * @param hKeys Hash键集合
	 * @return Hash对象集合
	 */
	public <T> List<T> getMultiCacheMapValue(final String key, final Collection<Object> hKeys) {
		return redisTemplate.opsForHash().multiGet(key, hKeys);
	}

	/**
	 * 指定缓存失效时间
	 * @param key  键
	 * @param time 时间(秒)
	 * @return Boolean
	 */
	public Boolean expire(String key, Long time) {
		try {
			if (time > 0) {
				redisTemplate.expire(key, time, TimeUnit.SECONDS);
			}
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 根据key获取过期时间
	 * @param key 键 不能为 null
	 * @return 时间(秒) 返回0 代表为永久有效
	 */
	public Long getExpire(String key) {
		return redisTemplate.getExpire(key, TimeUnit.SECONDS);
	}

	/**
	 * 判断 key是否存在
	 * @param key 键
	 * @return true 存在 false不存在
	 */
	public Boolean hasKey(String key) {
		try {
			return redisTemplate.hasKey(key);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 删除缓存
	 * @param key 可以传一个值 或多个
	 */
	public void del(String... key) {
		if (key != null && key.length > 0) {
			if (key.length == 1) {
				redisTemplate.delete(key[0]);
			} else {
				redisTemplate.delete(Arrays.asList(key));
			}
		}
	}

	/**
	 * 普通缓存获取
	 * @param key 键
	 * @return 值
	 */
	public Object get(String key) {
		return key == null ? null : redisTemplate.opsForValue().get(key);
	}

	/**
	 * @Description (直接获取对象)
	 * @Date 2022/11/24 15:49
	 * @param key
	 * @param clazz
	 * @Return T
	 * @Throws
	 * @Author hewen
	 */
	public <T> T getObject(String key, Class<T> clazz) {
		Object o = redisTemplate.opsForValue().get(key);
		if (o != null) {
			return JSON.parseObject(JSON.toJSON(o).toString(), clazz);
		} else {
			return null;
		}
	}

	/**
	 * 批量获取keys
	 * @param prefix 前缀
	 * @return keys集合
	 */
	public Set<String> keys(String prefix) {
		if (org.apache.commons.lang3.StringUtils.isBlank(prefix)) {
			return null;
		}
		return redisTemplate.keys(prefix + "*");
	}

	public Collection<String> normalKeys(final String pattern) {
		return redisTemplate.keys(pattern);
	}

	/**
	 * 批量插入
	 * @param source 数据源
	 */
	public void multiSave(Map<String, Object> source) {
		if (source == null || source.isEmpty()) {
			return;
		}
		redisTemplate.opsForValue().multiSet(source);
	}

	/**
	 * 普通缓存放入
	 * @param key   键
	 * @param value 值
	 * @return true成功 false失败
	 */
	public Boolean set(String key, Object value) {
		try {
			redisTemplate.opsForValue().set(key, value);
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 普通缓存放入并设置时间
	 * @param key   键
	 * @param value 值
	 * @param time  时间(秒) time要大于0 如果time小于等于0 将设置无限期
	 * @return true成功 false 失败
	 */
	public Boolean set(String key, Object value, Long time) {
		try {
			if (time > 0) {
				redisTemplate.opsForValue().set(key, value, time, TimeUnit.SECONDS);
			} else {
				set(key, value);
			}
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 递增
	 * @param key   键
	 * @param delta 要增加几(大于0)
	 * @return Long
	 */
	public Long incr(String key, Long delta) {
		if (delta < 0) {
			throw new RuntimeException("递增因子必须大于0");
		}
		return redisTemplate.opsForValue().increment(key, delta);
	}

	/**
	 * 递减
	 * @param key   键
	 * @param delta 要减少几(小于0)
	 * @return Long
	 */
	public Long decr(String key, Long delta) {
		if (delta < 0) {
			throw new RuntimeException("递减因子必须大于0");
		}
		return redisTemplate.opsForValue().increment(key, -delta);
	}

	/**
	 * HashGet
	 * @param key  键 不能为 null
	 * @param item 项 不能为 null
	 * @return 值
	 */
	public Object hget(String key, String item) {
		return redisTemplate.opsForHash().get(key, item);
	}

	/**
	 * 获取 hashKey对应的所有键值
	 * @param key 键
	 * @return 对应的多个键值
	 */
	public Map<Object, Object> hmget(String key) {
		return redisTemplate.opsForHash().entries(key);
	}

	/**
	 * HashSet
	 * @param key 键
	 * @param map 对应多个键值
	 * @return true 成功 false 失败
	 */
	public Boolean hmset(String key, Map<String, Object> map) {
		try {
			redisTemplate.opsForHash().putAll(key, map);
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * HashSet 并设置时间
	 * @param key  键
	 * @param map  对应多个键值
	 * @param time 时间(秒)
	 * @return true成功 false失败
	 */
	public Boolean hmset(String key, Map<String, Object> map, Long time) {
		try {
			redisTemplate.opsForHash().putAll(key, map);
			if (time > 0) {
				expire(key, time);
			}
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 向一张hash表中放入数据,如果不存在将创建
	 * @param key   键
	 * @param item  项
	 * @param value 值
	 * @return true 成功 false失败
	 */
	public Boolean hset(String key, String item, Object value) {
		try {
			redisTemplate.opsForHash().put(key, item, value);
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 向一张hash表中放入数据,如果不存在将创建
	 * @param key   键
	 * @param item  项
	 * @param value 值
	 * @param time  时间(秒) 注意:如果已存在的hash表有时间,这里将会替换原有的时间
	 * @return true 成功 false失败
	 */
	public Boolean hset(String key, String item, Object value, Long time) {
		try {
			redisTemplate.opsForHash().put(key, item, value);
			if (time > 0) {
				expire(key, time);
			}
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 删除hash表中的值
	 * @param key  键 不能为 null
	 * @param item 项 可以使多个不能为 null
	 */
	public void hdel(String key, Object... item) {
		redisTemplate.opsForHash().delete(key, item);
	}

	/**
	 * 判断hash表中是否有该项的值
	 * @param key  键 不能为 null
	 * @param item 项 不能为 null
	 * @return true 存在 false不存在
	 */
	public Boolean hHasKey(String key, String item) {
		return redisTemplate.opsForHash().hasKey(key, item);
	}

	/**
	 * hash递增 如果不存在,就会创建一个 并把新增后的值返回
	 * @param key  键
	 * @param item 项
	 * @param by   要增加几(大于0)
	 * @return Double
	 */
	public Double hincr(String key, String item, Double by) {
		return redisTemplate.opsForHash().increment(key, item, by);
	}

	/**
	 * hash递减
	 * @param key  键
	 * @param item 项
	 * @param by   要减少记(小于0)
	 * @return Double
	 */
	public Double hdecr(String key, String item, Double by) {
		return redisTemplate.opsForHash().increment(key, item, -by);
	}

	/**
	 * 根据 key获取 Set中的所有值
	 * @param key 键
	 * @return Set
	 */
	public Set<Object> sGet(String key) {
		try {
			return redisTemplate.opsForSet().members(key);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
	}

	/**
	 * 根据value从一个set中查询,是否存在
	 * @param key   键
	 * @param value 值
	 * @return true 存在 false不存在
	 */
	public Boolean sHasKey(String key, Object value) {
		try {
			return redisTemplate.opsForSet().isMember(key, value);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 将数据放入set缓存
	 * @param key    键
	 * @param values 值 可以是多个
	 * @return 成功个数
	 */
	public Long sSet(String key, Object... values) {
		try {
			return redisTemplate.opsForSet().add(key, values);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return 0L;
		}
	}

	/**
	 * 将set数据放入缓存
	 * @param key    键
	 * @param time   时间(秒)
	 * @param values 值 可以是多个
	 * @return 成功个数
	 */
	public Long sSetAndTime(String key, Long time, Object... values) {
		try {
			Long count = redisTemplate.opsForSet().add(key, values);
			if (time > 0) {
				expire(key, time);
			}
			return count;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return 0L;
		}
	}

	/**
	 * 获取set缓存的长度
	 * @param key 键
	 * @return Long
	 */
	public Long sGetSetSize(String key) {
		try {
			return redisTemplate.opsForSet().size(key);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return 0L;
		}
	}

	/**
	 * 移除值为value的
	 * @param key    键
	 * @param values 值 可以是多个
	 * @return 移除的个数
	 */
	public Long setRemove(String key, Object... values) {
		try {
			return redisTemplate.opsForSet().remove(key, values);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return 0L;
		}
	}

	/**
	 * 获取list缓存的内容
	 * @param key   键
	 * @param start 开始
	 * @param end   结束 0 到 -1 代表所有值
	 * @return List
	 */
	public List<Object> lGet(String key, Long start, Long end) {
		try {
			return redisTemplate.opsForList().range(key, start, end);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
	}

	/**
	 * 获取list缓存的长度
	 * @param key 键
	 * @return Long
	 */
	public Long lGetListSize(String key) {
		try {
			return redisTemplate.opsForList().size(key);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return 0L;
		}
	}

	/**
	 * 通过索引 获取list中的值
	 * @param key   键
	 * @param index 索引 index>=0时， 0 表头，1 第二个元素，依次类推；
	 *              index<0时，-1，表尾，-2倒数第二个元素，依次类推
	 * @return Object
	 */
	public Object lGetIndex(String key, Long index) {
		try {
			return redisTemplate.opsForList().index(key, index);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
	}

	/**
	 * 通过索引 获取list中的值
	 * @param key 键
	 * @return Object
	 */
	public Object lGetLeftPop(String key) {
		try {
			return redisTemplate.opsForList().leftPop(key);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return null;
		}
	}

	/**
	 * 将list放入缓存
	 * @param key   键
	 * @param value 值
	 * @return Boolean
	 */
	public Boolean lSet(String key, Object value) {
		try {
			redisTemplate.opsForList().rightPush(key, value);
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 将list放入缓存
	 * @param key   键
	 * @param value 值
	 * @param time  时间(秒)
	 * @return Boolean
	 */
	public Boolean lSet(String key, Object value, Long time) {
		try {
			redisTemplate.opsForList().rightPush(key, value);
			if (time > 0) {
				expire(key, time);
			}
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 将list放入缓存
	 * @param key   键
	 * @param value 值
	 * @return Boolean
	 */
	public Boolean lSet(String key, List<Object> value) {
		try {
			redisTemplate.opsForList().rightPushAll(key, value);
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 将list放入缓存
	 * @param key   键
	 * @param value 值
	 * @param time  时间(秒)
	 * @return Boolean
	 */
	public Boolean lSet(String key, List<Object> value, Long time) {
		try {
			redisTemplate.opsForList().rightPushAll(key, value);
			if (time > 0) {
				expire(key, time);
			}
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 根据索引修改list中的某条数据
	 * @param key   键
	 * @param index 索引
	 * @param value 值
	 * @return Boolean
	 */
	public Boolean lUpdateIndex(String key, Long index, Object value) {
		try {
			redisTemplate.opsForList().set(key, index, value);
			return true;
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return false;
		}
	}

	/**
	 * 移除N个值为value
	 * @param key   键
	 * @param count 移除多少个
	 * @param value 值
	 * @return 移除的个数
	 */
	public Long lRemove(String key, Long count, Object value) {
		try {
			return redisTemplate.opsForList().remove(key, count, value);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
			return 0L;
		}
	}

	/**
	 * 添加经纬度信息
	 * redis命令： geoadd key 116.405285 39.904989 "北京"
	 * @param key    key
	 * @param point  坐标
	 * @param member 成员
	 * @return java.lang.Long
	 */
	public Long geoAdd(String key, Point point, Object member) {
		if (redisTemplate.hasKey(key)) {
			redisTemplate.opsForGeo().remove(key, member);
		}
		return redisTemplate.opsForGeo().add(key, point, member);
	}

	/**
	 * 查找指定key的经纬度信息，可以指定多个member，批量返回
	 * redis命令： geopos key 北京
	 * @param key     key
	 * @param members 成员
	 * @return 坐标
	 */
	public List<Point> geoPos(String key, String... members) {
		return redisTemplate.opsForGeo().position(key, members);
	}

	/**
	 * 返回两个位置的距离，可以指定单位，比如米m，千米km，英里mi，英尺ft
	 * redis命令： geodist key 北京 上海
	 * @param key     key
	 * @param member1 成员1
	 * @param member2 成员2
	 * @param metric  单位
	 */
	public Distance geoDist(String key, String member1, String member2, Metric metric) {
		return redisTemplate.opsForGeo().distance(key, member1, member2, metric);
	}

	/**
	 * 根据给定的经纬度，返回半径不超过指定距离的元素
	 * redis命令： georadius key 116.405285 39.904989 100 km WITHDIST WITHCOORD ASC
	 * @param key    key
	 * @param circle 半径信息
	 * @param count  限定返回的记录数
	 * @return 满足条件的数据
	 */
	public GeoResults<RedisGeoCommands.GeoLocation<Object>> geoRadius(String key, Circle circle, long count) {
		// includeDistance 包含距离
		// includeCoordinates 包含经纬度
		// sortAscending 正序排序
		// limit 限定返回的记录数
		RedisGeoCommands.GeoRadiusCommandArgs args = RedisGeoCommands.GeoRadiusCommandArgs.newGeoRadiusArgs()
				.includeDistance().includeCoordinates().sortAscending().limit(count);
		return redisTemplate.opsForGeo().radius(key, circle, args);
	}

	/**
	 * 根据指定的地点查询半径在指定范围内的位置
	 * redis命令： georadiusbymember key 北京 100 km WITHDIST WITHCOORD ASC COUNT 5
	 * @param key      key
	 * @param member   成员
	 * @param distance 距离
	 * @param count    限定返回的记录数
	 */
	public GeoResults<RedisGeoCommands.GeoLocation<Object>> geoRadiusByMember(
			String key, String member, Distance distance, long count) {
		// includeDistance 包含距离
		// includeCoordinates 包含经纬度
		// sortAscending 正序排序
		// limit 限定返回的记录数
		RedisGeoCommands.GeoRadiusCommandArgs args = RedisGeoCommands.GeoRadiusCommandArgs.newGeoRadiusArgs()
				.includeDistance().includeCoordinates().sortAscending().limit(count);
		return redisTemplate.opsForGeo().radius(key, member, distance, args);
	}

	/**
	 * 获取一个或多个位置元素的 geohash 值
	 * redis命令： geohash key 北京
	 * @param key     key
	 * @param members 成员
	 */
	public List<String> geoHash(String key, String... members) {
		return redisTemplate.opsForGeo().hash(key, members);
	}

	public <T> void addByBloomFilter(BloomFilterHelper<T> bloomFilterHelper, String key, T value) {
		Preconditions.checkArgument(bloomFilterHelper != null, "bloomFilterHelper不能为空");
		int[] offset = bloomFilterHelper.murmurHashOffset(value);
		for (int i : offset) {
			redisTemplate.opsForValue().setBit(key, i, true);
		}
	}

	public <T> boolean includeByBloomFilter(BloomFilterHelper<T> bloomFilterHelper, String key, T value) {
		Preconditions.checkArgument(bloomFilterHelper != null, "bloomFilterHelper不能为空");
		int[] offset = bloomFilterHelper.murmurHashOffset(value);
		for (int i : offset) {
			if (Boolean.FALSE.equals(redisTemplate.opsForValue().getBit(key, i))) {
				return false;
			}
		}
		return true;
	}

	public void unlock(String lockKey, String value) {
		unlock(LOCK_PREFIX + lockKey, value, 0, TimeUnit.MILLISECONDS);
	}

	public void unlock(final String lockKey, final String uuid, long delayTime, TimeUnit unit) {
		if (!StringUtils.hasLength(lockKey)) {
			return;
		}
		if (delayTime <= 0) {
			doUnlock(lockKey, uuid);
		} else {
			EXECUTOR_SERVICE.schedule(() -> doUnlock(lockKey, uuid), delayTime, unit);
		}
	}

	/**
	 * @param uuid    client(最好是唯一键的)
	 * @param lockKey key
	 */
	private void doUnlock(final String lockKey, final String uuid) {
		String val = (String) redisTemplate.opsForValue().get(lockKey);
		if (val != null && !val.isEmpty()) {
			final String[] values = val.split(Pattern.quote(DELIMITER));
			if (values.length == 0) {
				return;
			}
			if (uuid.equals(values[1])) {
				redisTemplate.delete(lockKey);
				log.info(" unlock  ....{}  {}   ", lockKey, val);
			}
		}
	}

	public boolean lock(String lockKey, final String uuid,
	                    long timeout, final TimeUnit unit) {
		final long milliseconds = Expiration.from(timeout, unit).getExpirationTimeInMilliseconds();
		log.info("  lockKey {}    {}", lockKey, uuid);
		SessionCallback<Boolean> sessionCallback = new SessionCallback<>() {
			List<Object> exec = null;

			@Override
			@SuppressWarnings("unchecked")
			public Boolean execute(RedisOperations operations) throws DataAccessException {
				operations.multi();
				redisTemplate.opsForValue().setIfAbsent(
						LOCK_PREFIX + lockKey, (System.currentTimeMillis() + milliseconds) + DELIMITER + uuid);
				redisTemplate.expire(LOCK_PREFIX + lockKey, timeout, TimeUnit.SECONDS);
				exec = operations.exec();
				if (!exec.isEmpty()) {
					//return (Boolean) exec.get(0);
					if ((Boolean) exec.get(0)) {
						return true;
					} else {
						String oldVal = (String) redisTemplate.opsForValue().get(lockKey);
						if (oldVal != null && !oldVal.isEmpty()) {
							final String[] oldValues = oldVal.split(Pattern.quote(DELIMITER));
							return Long.parseLong(oldValues[0]) + 1 <= System.currentTimeMillis();
						}
					}
				}
				return false;
			}
		};
		return (Boolean) redisTemplate.execute(sessionCallback);
	}

	public Boolean lSetExpireAtDate(String key, List<Object> val, Date date) {
		if (date == null || date.getTime() <= System.currentTimeMillis()) {
			return false;
		}
		SessionCallback<Boolean> sessionCallback = new SessionCallback<>() {
			List<Object> result = null;

			@Override
			public Boolean execute(RedisOperations operations) throws DataAccessException {
				operations.multi();
				redisTemplate.opsForList().rightPushAll(key, val);
				redisTemplate.expireAt(key, date);
				result = operations.exec();
				if (!result.isEmpty()) {
					return (Boolean) result.get(1);
				}
				return false;
			}
		};
		Object execute = redisTemplate.execute(sessionCallback);
		return (Boolean) execute;
	}

}
