package com.pe.yapez_catalog;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.springframework.data.redis.cache.RedisCache;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.test.util.ReflectionTestUtils;

import com.pe.yapez_catalog.core.config.RedisCacheConfig;

class RedisCacheConfigTest {

    @Test
    void createsCachesWithConfiguredTtlAndNullCachingDisabled() {
        RedisCacheConfig configuration = new RedisCacheConfig();
        ReflectionTestUtils.setField(configuration, "redisMaxTimeToLive", 30L);

        RedisCacheManager cacheManager = configuration.cacheManager(mock(RedisConnectionFactory.class));
        RedisCache cache = (RedisCache) cacheManager.getCache("configurations");

        assertThat(cache).isNotNull();
        assertThat(cache.getCacheConfiguration().getTtl()).isEqualTo(Duration.ofMinutes(30));
        assertThat(cache.getCacheConfiguration().getAllowCacheNullValues()).isFalse();
    }
}
