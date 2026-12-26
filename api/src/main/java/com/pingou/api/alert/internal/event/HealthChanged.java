package com.pingou.api.alert.internal.event;

import com.pingou.api.alert.internal.enums.Transition;

import java.time.Instant;

public record HealthChanged(

        String monitorId,
        Transition transition,
        Instant occurredAt

) {}
