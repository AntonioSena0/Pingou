package com.pingou.api.monitor;

import lombok.Builder;

import java.util.Set;

@Builder
public record MonitorTarget(

        String id,
        String url,
        int intervalSeconds,
        Set<Integer> expectedStatuses

) {

    public boolean accepts(int status) {
        return expectedStatuses.isEmpty()
                ? status < 500
                : expectedStatuses.contains(status);
    }

    public String getId() {
        return id;
    }

}
