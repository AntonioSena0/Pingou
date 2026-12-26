package com.pingou.api.check.internal.scheduler;

import com.pingou.api.check.internal.service.CheckResultService;
import com.pingou.api.monitor.MonitorTarget;
import com.pingou.api.monitor.MonitorFinder;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Component
@RequiredArgsConstructor
public class CheckScheduler {

    private final MonitorFinder monitorFinder;
    private final CheckResultService checkResultService;
    private final Map<String, Instant> nextRuns = new HashMap<>();

    @Scheduled(fixedDelay = 5, timeUnit = TimeUnit.SECONDS)
    void runDueChecks() {
        Instant now = Instant.now();
        List<MonitorTarget> active = monitorFinder.findActive();

        nextRuns.keySet().retainAll(active
                .stream()
                .map(MonitorTarget::getId)
                .toList()
        );

        List<MonitorTarget> due = active
                .stream()
                .filter(m -> !nextRuns.getOrDefault(m.getId(), now).isAfter(now))
                .toList();

        due.forEach(m -> {
            nextRuns.put(m.id(), now.plusSeconds(m.intervalSeconds()));
            checkResultService.dispatch(m);
        });
    }

}
