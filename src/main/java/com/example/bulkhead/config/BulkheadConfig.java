package com.example.bulkhead.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.concurrent.*;

@Configuration
@Profile("bulkhead")
public class BulkheadConfig {

    @Bean("paymentExecutor")
    public ExecutorService paymentExecutor() {
        return new ThreadPoolExecutor(
                2,
                2,
                0L,
                TimeUnit.MILLISECONDS,
                new ArrayBlockingQueue<>(1),
                new ThreadPoolExecutor.AbortPolicy()
        );
    }

    @Bean("statusExecutor")
    public ExecutorService statusExecutor() {
        return Executors.newFixedThreadPool(2);
    }
}
