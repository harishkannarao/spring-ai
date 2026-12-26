package com.harishkannarao.spring.spring_ai.config;

import com.harishkannarao.spring.spring_ai.filter.AccessLoggingFilter;
import com.harishkannarao.spring.spring_ai.filter.RequestTracingFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

import java.util.Collections;
import java.util.List;

@Configuration
public class FilterConfiguration {

	@Bean("requestTracingFilter")
	public FilterRegistrationBean<RequestTracingFilter> registerRequestTracingFilter() {
		FilterRegistrationBean<RequestTracingFilter> filterRegistrationBean = new FilterRegistrationBean<>(new RequestTracingFilter());
		filterRegistrationBean.setName(RequestTracingFilter.NAME);
		filterRegistrationBean.setOrder(Ordered.HIGHEST_PRECEDENCE);
		filterRegistrationBean.setUrlPatterns(Collections.singletonList(RequestTracingFilter.PATH));
		return filterRegistrationBean;
	}

	@Bean("accessLoggingFilter")
	public FilterRegistrationBean<AccessLoggingFilter> accessLoggingFilter() {
		FilterRegistrationBean<AccessLoggingFilter> registration = new FilterRegistrationBean<>();
		registration.setFilter(new AccessLoggingFilter());
		registration.setName(AccessLoggingFilter.NAME);
		registration.setUrlPatterns(List.of(AccessLoggingFilter.PATH));
		registration.setOrder(Ordered.HIGHEST_PRECEDENCE + 1);
		registration.setEnabled(true);
		return registration;
	}
}
