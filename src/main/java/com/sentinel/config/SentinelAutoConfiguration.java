package com.sentinel.config;

import com.sentinel.filters.GatewayLogger;
import com.sentinel.servlets.ProxyServlet;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SentinelAutoConfiguration {

    @Bean
    public FilterRegistrationBean<GatewayLogger> sentinelLogger() {
        FilterRegistrationBean<GatewayLogger> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new GatewayLogger());
        registrationBean.addUrlPatterns("/*");
        registrationBean.setOrder(1); // Run this before other filters
        return registrationBean;
    }

    @Bean
    public ServletRegistrationBean<ProxyServlet> sentinelProxy() {
        ServletRegistrationBean<ProxyServlet> registrationBean = new ServletRegistrationBean<>(
                new ProxyServlet(), "/gateway/*");
        registrationBean.setName("SentinelProxy");
        return registrationBean;
    }
}