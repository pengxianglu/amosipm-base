package com.amosipm.cloud.common.config;

import com.amosipm.cloud.common.security.AesService;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@LoadBalancerClients
public class XddCloudBootStrapConfiguration {
    @Bean
    public AesService aesService() {
        return new AesService();
    }
}
