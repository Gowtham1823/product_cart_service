package org.projects.product_cart_service.Configurations;

import org.projects.product_cart_service.Models.Products;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class ApplicationConfig {

    @Bean
    public RedisTemplate<String, Object> productRedisTemplate(RedisConnectionFactory redisConnectionFactory){
        RedisTemplate<String, Object> redisTemplate = new RedisTemplate<>();
        redisTemplate.setConnectionFactory(redisConnectionFactory);

        // Keys as readable strings
        redisTemplate.setKeySerializer(new StringRedisSerializer());
        redisTemplate.setHashKeySerializer(new StringRedisSerializer());

        // Values as clean JSON instead of Java binary serialization
        Jackson2JsonRedisSerializer<Products> serializer =
                new Jackson2JsonRedisSerializer<>(Products.class);

        redisTemplate.setValueSerializer(serializer);
        redisTemplate.setHashValueSerializer(serializer);


        redisTemplate.afterPropertiesSet();
        return redisTemplate;


    }
}
