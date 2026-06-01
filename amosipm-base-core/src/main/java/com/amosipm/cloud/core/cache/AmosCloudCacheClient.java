package com.amosipm.cloud.core.cache;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ScanOptions;

@RequiredArgsConstructor
public class AmosCloudCacheClient extends RedisTemplate<String, Object> {

    private final static String REDIS_KEY_PREFIX = "amosipm:";

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${amosipm.cache.expire-time:1800}")
    private Long expireTime;

    /**
     * 通过通配符查询匹配的key列表
     *
     * @param keyPattern
     * @return
     */
    public List<String> findAllKeys(String keyPattern) {
        List<String> keysToDelete = new ArrayList<>();
        // 扫描匹配特定模式的键
        this.execute((RedisCallback<Object>) (connection) -> {
            Cursor<byte[]> cursor = connection.scan(ScanOptions.scanOptions().match(keyPattern).count(1000).build());
            while (cursor.hasNext()) {
                keysToDelete.add(REDIS_KEY_PREFIX.concat(new String(cursor.next(), StandardCharsets.UTF_8)));
            }
            return null;
        });
        return keysToDelete;
    }

    /**
     * 通过通配符删除匹配的key
     *
     * @param keyPattern
     */
    public void deleteAllKeys(String keyPattern) {
        List<String> keysToDelete = findAllKeys(keyPattern);
        super.delete(keysToDelete);
    }

    public Boolean deleteByKey(String key) {
        return super.delete(REDIS_KEY_PREFIX.concat(key));
    }

    /**
     * 设置缓存
     *
     * @param key   key
     * @param value key
     */
    public <V> void put(String key, V value) {
        this.put(key, value, expireTime, TimeUnit.SECONDS);
    }

    /**
     * 设置缓存
     *
     * @param key        key
     * @param value      key
     * @param expireTime 过期时间
     * @param timeUnit   时间单位
     */
    public <V> void put(String key, V value, Long expireTime, TimeUnit timeUnit) {
        key = REDIS_KEY_PREFIX.concat(key);
        this.opsForValue().set(key, value, expireTime, timeUnit);
    }


    /**
     * 设置缓存
     *
     * @param key   key
     * @param value value
     * @return Boolean
     */
    public <V> Boolean putIfAbsent(String key, V value) {
        return putIfAbsent(key, value, expireTime, TimeUnit.SECONDS);
    }

    /**
     * 设置缓存
     *
     * @param key        key
     * @param value      value
     * @param expireTime expireTime
     * @param timeUnit   timeUnit
     * @return Boolean
     */
    public <V> Boolean putIfAbsent(String key, V value, Long expireTime, TimeUnit timeUnit) {
        key = REDIS_KEY_PREFIX.concat(key);
        return this.opsForValue().setIfAbsent(key, value, expireTime, timeUnit);
    }

    /**
     * 获取缓存
     *
     * @param key key
     * @return value
     */
    public <V> V get(String key) {
        key = REDIS_KEY_PREFIX.concat(key);
        return (V) this.opsForValue().get(key);
    }
}
