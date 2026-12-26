package com.pingou.api.alert.internal.model;

import com.pingou.api.alert.internal.enums.HealthStatus;
import com.pingou.api.alert.internal.enums.Transition;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("monitor_health")
@Getter
public class MonitorHealth {

    @Id
    private String monitorId;

    private HealthStatus status = HealthStatus.UP;

    private int consecutiveFailures;

    public MonitorHealth(String monitorId) {
        this.monitorId = monitorId;
    }

    public Transition register(boolean successful) {

        if(successful) {
            boolean wasDown = status == HealthStatus.DOWN;
            status = HealthStatus.UP;
            consecutiveFailures = 0;
            return wasDown ? Transition.RECOVERED : Transition.NONE;
        }

        consecutiveFailures++;

        if(status != HealthStatus.DOWN && consecutiveFailures >= 3){
            status = HealthStatus.DOWN;
            return Transition.WENT_DOWN;
        }
        if(status == HealthStatus.UP) {
            status = HealthStatus.SUSPECT;
            return Transition.BECAME_SUSPECT;
        }

        return Transition.NONE;

    }

}
