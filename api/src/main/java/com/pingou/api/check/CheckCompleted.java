package com.pingou.api.check;

import java.time.Instant;

public record CheckCompleted(

    String monitorId,
    boolean successful,
    Instant checkedAt

) {}
