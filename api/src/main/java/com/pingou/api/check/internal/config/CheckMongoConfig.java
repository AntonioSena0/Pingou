package com.pingou.api.check.internal.config;

import com.pingou.api.check.internal.model.CheckResult;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
class CheckMongoConfig {

    @Bean
    ApplicationRunner checkResultsCollectionInitializer(MongoTemplate mongoTemplate){
        return args -> {
            if(!mongoTemplate.collectionExists(CheckResult.class)) {
                mongoTemplate.createCollection(CheckResult.class);
            }
         };
    }

}
