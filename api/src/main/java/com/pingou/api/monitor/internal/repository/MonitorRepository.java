package com.pingou.api.monitor.internal.repository;

import com.pingou.api.monitor.internal.model.Monitor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MonitorRepository extends MongoRepository<Monitor, String> {

    Page<Monitor> findAll(Pageable pageable);

    List<Monitor> findByActiveTrue();

}
