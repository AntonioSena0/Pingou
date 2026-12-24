package com.pingou.api.monitor.internal.mapper;

import com.pingou.api.monitor.Monitor;
import com.pingou.api.monitor.internal.dto.MonitorRequest;
import com.pingou.api.monitor.internal.dto.MonitorResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class MonitorMapper {

    public Monitor toMonitor(MonitorRequest monitorRequest) {
        return Monitor
                .builder()
                .name(monitorRequest.name())
                .url(monitorRequest.url())
                .intervalSeconds(monitorRequest.intervalSeconds())
                .expectedStatuses(monitorRequest.expectedStatuses())
                .build();
    }

    public MonitorResponse toMonitorResponse(Monitor monitor) {
        return MonitorResponse
                .builder()
                .id(monitor.getId())
                .name(monitor.getName())
                .url(monitor.getUrl())
                .intervalSeconds(monitor.getIntervalSeconds())
                .expectedStatuses(monitor.getExpectedStatuses())
                .active(monitor.isActive())
                .createdAt(monitor.getCreatedAt())
                .build();
    }

}
