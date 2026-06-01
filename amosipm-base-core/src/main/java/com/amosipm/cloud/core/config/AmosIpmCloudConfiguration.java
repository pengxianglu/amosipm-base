package com.amosipm.cloud.core.config;

import com.amosipm.cloud.common.interceptor.FeignInterceptor;
import com.amosipm.cloud.common.security.JwtService;
import com.amosipm.cloud.core.cache.AmosCloudCacheClient;
import com.amosipm.cloud.core.filter.ContextFilter;
import com.amosipm.cloud.core.filter.LocalLoadHeaderFilter;
import com.github.pagehelper.PageInterceptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;

/**
 * 底座配置类
 *
 * @author Amos
 */
@Configuration
@Order(Ordered.HIGHEST_PRECEDENCE)
@EnableFeignClients(basePackages = "com.amosipm.cloud", defaultConfiguration = FeignInterceptor.class)
@ComponentScan(basePackages = "com.amosipm.cloud")
public class AmosIpmCloudConfiguration {

    private static final Logger logger = LoggerFactory.getLogger(AmosIpmCloudConfiguration.class);

    @Bean
    public FilterRegistrationBean<ContextFilter> contextFilterBean(
            @Autowired(required = false) AmosCloudCacheClient xddCloudCacheClient, JwtService jwtService) {
        FilterRegistrationBean<ContextFilter> filterRegistrationBean = new FilterRegistrationBean<>();
        filterRegistrationBean.setFilter(new ContextFilter(xddCloudCacheClient, jwtService));
        filterRegistrationBean.setOrder(Ordered.HIGHEST_PRECEDENCE);
        filterRegistrationBean.addUrlPatterns("/*");
        return filterRegistrationBean;
    }

    @Bean
    public FilterRegistrationBean<LocalLoadHeaderFilter> loadHeaderFilterFilterBean() {
        FilterRegistrationBean<LocalLoadHeaderFilter> filterRegistrationBean = new FilterRegistrationBean<>();
        filterRegistrationBean.setFilter(new LocalLoadHeaderFilter());
        filterRegistrationBean.addUrlPatterns("/*");
        return filterRegistrationBean;
    }

    @Bean(value = "redisTemplate")
    @Primary
    @SuppressWarnings("unchecked")
    public AmosCloudCacheClient amosCloudCacheClient(RedisConnectionFactory redisConnectionFactory) {
        AmosCloudCacheClient amosCloudCacheClient = new AmosCloudCacheClient();
        amosCloudCacheClient.setConnectionFactory(redisConnectionFactory);
        amosCloudCacheClient.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        return amosCloudCacheClient;
    }

    @Bean
    public PageInterceptor pageInterceptor() {
        return new PageInterceptor();
    }
}
