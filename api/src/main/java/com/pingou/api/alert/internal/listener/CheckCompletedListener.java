package com.pingou.api.alert.internal.listener;

import com.pingou.api.alert.internal.enums.Transition;
import com.pingou.api.alert.internal.event.HealthChanged;
import com.pingou.api.alert.internal.model.Incident;
import com.pingou.api.alert.internal.model.MonitorHealth;
import com.pingou.api.alert.internal.repository.IncidentRepository;
import com.pingou.api.alert.internal.repository.MonitorHealthRepository;
import com.pingou.api.check.CheckCompleted;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class CheckCompletedListener {

    private final MonitorHealthRepository monitorHealthRepository;
    private final IncidentRepository incidentRepository;
    private final ApplicationEventPublisher applicationEventPublisher;

    @EventListener
    @Transactional
    void on(CheckCompleted event) {

        MonitorHealth health = monitorHealthRepository.findById(event.monitorId())
                .orElseGet(() -> new MonitorHealth(event.monitorId()));

        Transition transition = health.register(event.successful());
        monitorHealthRepository.save(health);

        if(transition == Transition.WENT_DOWN){
            incidentRepository.save(new Incident(event.monitorId(), event.checkedAt()));
        }

        if(transition == Transition.RECOVERED) {
            incidentRepository.findByMonitorIdAndClosedAtIsNull(event.monitorId())
                    .ifPresent(incident -> {
                        incident.close(event.checkedAt());
                        incidentRepository.save(incident);
                    });
        }

        if(transition != Transition.NONE) {
            applicationEventPublisher.publishEvent(new HealthChanged(
                    event.monitorId(), transition, event.checkedAt()
            ));
        }

    }

}
