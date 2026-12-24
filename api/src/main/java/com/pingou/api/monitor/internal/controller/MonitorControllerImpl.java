package com.pingou.api.monitor.internal.controller;

import com.pingou.api.monitor.internal.dto.MonitorRequest;
import com.pingou.api.monitor.internal.dto.MonitorResponse;
import com.pingou.api.monitor.internal.service.MonitorService;
import com.pingou.api.shared.ApiEnvelope;
import com.pingou.api.shared.ApiVersion;
import com.pingou.api.shared.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/" + ApiVersion.V1 + "/monitors")
@RequiredArgsConstructor
public class MonitorControllerImpl implements MonitorController{

    private final MonitorService monitorService;

    @Override
    @GetMapping
    public ResponseEntity<ApiEnvelope<PageResponse<MonitorResponse>>> findAll(
            @PageableDefault(page = 0, size = 20, sort = {"createdAt"}, direction = Sort.Direction.ASC) Pageable pageable
    ) {

        Page<MonitorResponse> pageProducts = monitorService.findAll(pageable);

        return ResponseEntity.ok(ApiEnvelope.of(
                ApiVersion.V1,
                new PageResponse<>(
                    pageProducts.getContent(),
                    pageProducts.getNumber(),
                    pageProducts.getSize(),
                    pageProducts.getTotalElements(),
                    pageProducts.getTotalPages()
        )));
    }

    @Override
    @PostMapping
    public ResponseEntity<ApiEnvelope<MonitorResponse>> create(@RequestBody @Valid MonitorRequest monitorRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiEnvelope.of(
                ApiVersion.V1,
                monitorService.create(monitorRequest))
        );
    }

}
