package com.pingou.api.monitor.internal.dto;

import lombok.Builder;

import java.time.Instant;
import java.util.Set;

@Builder
public record MonitorResponse(

        String id,
        String name,
        String url,
        int intervalSeconds,
        Set<Integer> expectedStatuses,
        boolean active,
        Instant createdAt

) {}
