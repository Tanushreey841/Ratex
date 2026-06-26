package com.ratex.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.time.Clock;
import java.util.concurrent.Executor;

@Configuration
public class AppConfig {

    /**
     * System clock bean used throughout the application.
     */
    @Bean
    public Clock systemClock() {
        return Clock.systemUTC();
    }

    /**
     * Common async executor.
     */
    @Bean(name = "taskExecutor")
    public Executor taskExecutor() {

        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        executor.setCorePoolSize(5);
        executor.setMaxPoolSize(20);
        executor.setQueueCapacity(200);
        executor.setThreadNamePrefix("ratex-");

        executor.initialize();

        return executor;
    }

}