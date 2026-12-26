package com.pingou.api.check.internal.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.TimeSeries;

import java.time.Instant;

@TimeSeries(
        collection = "check_results",
        timeField = "checkedAt",
        metaField = "monitorId",
        expireAfter = "30d"
)
public record CheckResult(

    @Id
    String id,
    String monitorId,
    Instant checkedAt,
    boolean successful,
    Integer httpStatus,
    long durationMs,
    String errorMessage

) {}
