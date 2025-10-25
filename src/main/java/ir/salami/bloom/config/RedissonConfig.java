package ir.salami.bloom.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("redisson")
public class RedissonConfig {

    private String redisUrl;

    public String getRedisUrl() {
        return redisUrl;
    }

}
