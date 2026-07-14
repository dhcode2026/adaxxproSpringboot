package com.adz.adzimpression.config;

import org.apache.catalina.filters.RemoteIpFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TomcatConfig {

    @Bean
    public RemoteIpFilter remoteIpFilter() {
        RemoteIpFilter filter = new RemoteIpFilter();
        filter.setProtocolHeader("X-Forwarded-Proto");
        filter.setRemoteIpHeader("X-Forwarded-For");
        return filter;
    }
}
