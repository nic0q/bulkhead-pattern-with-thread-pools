package com.example.bulkhead.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
@Profile("no-bulkhead")
public class NoBulkHeadConfig {

    @Bean("sharedExecutor")
    public ExecutorService sharedExecutor() {
        return Executors.newFixedThreadPool(2);
    }

    @Bean("paymentExecutor")
    public ExecutorService paymentExecutor(
            @Qualifier("sharedExecutor") ExecutorService sharedExecutor) {
        return sharedExecutor;
    }

    @Bean("statusExecutor")
    public ExecutorService statusExecutor(
            @Qualifier("sharedExecutor") ExecutorService sharedExecutor) {
        return sharedExecutor;
    }
}
