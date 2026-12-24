package com.pingou.api.monitor.internal.controller;

import com.pingou.api.monitor.internal.dto.MonitorRequest;
import com.pingou.api.monitor.internal.dto.MonitorResponse;
import com.pingou.api.shared.ApiEnvelope;
import com.pingou.api.shared.PageResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface MonitorController {

    ResponseEntity<ApiEnvelope<PageResponse<MonitorResponse>>> findAll(Pageable pageable);
    ResponseEntity<ApiEnvelope<MonitorResponse>> create(MonitorRequest monitorRequest);

}
