package com.pingou.api.monitor.internal.service;

import com.pingou.api.monitor.internal.dto.MonitorRequest;
import com.pingou.api.monitor.internal.dto.MonitorResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MonitorService {

    Page<MonitorResponse> findAll(Pageable pageable);
    MonitorResponse create(MonitorRequest monitorRequest);

}
