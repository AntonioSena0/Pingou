package com.pingou.api.alert.internal.repository;

import com.pingou.api.alert.internal.model.MonitorHealth;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MonitorHealthRepository extends MongoRepository<MonitorHealth, String> {
}
