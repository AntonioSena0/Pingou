package com.pingou.api.alert.internal.listener;

import com.pingou.api.alert.internal.event.HealthChanged;
import lombok.extern.slf4j.Slf4j;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import java.time.Duration;

@Slf4j
@Component
public class HealthNotifier {

    @ApplicationModuleListener
    void on(HealthChanged event) {
        log.info("Sending alert: {}", event);
        log.info("Alert sent for monitor {}", event.monitorId());
    }

}
