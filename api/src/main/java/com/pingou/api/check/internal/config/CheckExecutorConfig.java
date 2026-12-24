package com.pingou.api.check.internal.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class CheckExecutorConfig {

    @Bean
    ExecutorService checkExecutor(@Value("${pingou.check.threads:10}") int threads) {
        return Executors.newFixedThreadPool(
                threads,
                Thread.ofPlatform().name("check-", 1).factory()
        );
    }

}
