package com.pingou.api.check.internal.repository;

import com.pingou.api.check.CheckResult;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CheckResultRepository extends MongoRepository<CheckResult, String> {
}
