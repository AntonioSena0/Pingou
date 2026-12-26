package com.pingou.api.check.internal.service;

import com.pingou.api.check.CheckCompleted;
import com.pingou.api.check.internal.model.CheckResult;
import com.pingou.api.check.internal.repository.CheckResultRepository;
import com.pingou.api.monitor.MonitorTarget;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.net.URI;
import java.time.Duration;
import java.time.Instant;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

@Slf4j
@Service
public class CheckResultServiceImpl implements CheckResultService {

    private final CheckResultRepository checkResultRepository;
    private final RestClient restClient;
    private final ExecutorService checkExecutor;
    private final Set<String> inProgress = ConcurrentHashMap.newKeySet();
    private final ApplicationEventPublisher applicationEventPublisher;

    public CheckResultServiceImpl(
            CheckResultRepository checkResultRepository,
            RestClient.Builder builder,
            ExecutorService checkExecutor,
            ApplicationEventPublisher applicationEventPublisher
    ) {
        this.checkResultRepository = checkResultRepository;
        this.restClient = builder.build();
        this.checkExecutor = checkExecutor;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    private long elapsedMs(long start) {
        return Duration.ofNanos(System.nanoTime() - start).toMillis();
    }

    @Override
    public void dispatch(MonitorTarget monitor) {

        if(!inProgress.add(monitor.getId())) {
            log.info("Skipping monitor {}: still in progress", monitor.getId());
            return;
        }

        CompletableFuture
                .runAsync(() -> check(monitor), checkExecutor)
                .whenComplete((ignored, error) -> {
                    inProgress.remove(monitor.getId());
                    if(error != null) {
                        log.error("Check failed for monitor {}", monitor.getId(), error);
                    }
                });

    }

    private CheckResult check(MonitorTarget monitor) {

        log.info("Checking {} on {}", monitor.url(), Thread.currentThread());
        Instant checkedAt = Instant.now();
        long start = System.nanoTime();
        Integer status = null;
        String error = null;

        try {
            status = restClient.get()
                    .uri(URI.create(monitor.url()))
                    .exchange((request, response) -> response.getStatusCode().value());
        } catch (RestClientException | IllegalArgumentException e) {
            error = NestedExceptionUtils.getMostSpecificCause(e).toString();
        }

        boolean successful = status != null && monitor.accepts(status);

        CheckResult result = checkResultRepository.insert(new CheckResult(null, monitor.getId(), checkedAt, successful, status, elapsedMs(start), error));
        applicationEventPublisher.publishEvent(new CheckCompleted(result.monitorId(), result.successful(), result.checkedAt()));
        return result;

    }

}
