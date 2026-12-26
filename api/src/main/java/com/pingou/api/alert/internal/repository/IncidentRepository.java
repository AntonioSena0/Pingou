package com.pingou.api.alert.internal.repository;

import com.pingou.api.alert.internal.model.Incident;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface IncidentRepository extends MongoRepository<Incident, String> {

    Optional<Incident> findByMonitorIdAndClosedAtIsNull(String monitorId);

}
