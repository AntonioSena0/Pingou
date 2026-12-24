package com.pingou.api.check.internal.service;

import com.pingou.api.check.CheckResult;
import com.pingou.api.check.internal.repository.CheckResultRepository;
import com.pingou.api.monitor.Monitor;
import com.pingou.api.monitor.MonitorFinder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.net.URI;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;

@Slf4j
@Service
public class CheckResultServiceImpl implements CheckResultService {

    private final MonitorFinder monitorFinder;
    private final CheckResultRepository checkResultRepository;
    private final RestClient restClient;
    private final ExecutorService checkExecutor;

    public CheckResultServiceImpl(
            MonitorFinder monitorFinder,
            CheckResultRepository checkResultRepository,
            RestClient.Builder builder,
            ExecutorService checkExecutor
    ) {
        this.monitorFinder = monitorFinder;
        this.checkResultRepository = checkResultRepository;
        this.restClient = builder.build();
        this.checkExecutor = checkExecutor;
    }

    @Override
    public List<CheckResult> checkAll() {
        return runChecks(monitorFinder.findActive());
    }

    @Override
    public List<CheckResult> runChecks(List<Monitor> monitors){

        if (monitors.isEmpty()) {
            return List.of();
        }

        log.info("Checking {} monitors", monitors.size());

        long start = System.nanoTime();

        List<CompletableFuture<CheckResult>> futures = monitors
                .stream()
                .map(monitor -> CompletableFuture.supplyAsync(() -> check(monitor), checkExecutor))
                .toList();

        List<CheckResult> results = futures
                .stream()
                .map(CompletableFuture::join)
                .toList();

        log.info("Round took {} ms", elapsedMs(start));

        return results;

    }

    private CheckResult check(Monitor monitor) {

        log.info("Checking {} on {}", monitor.getUrl(), Thread.currentThread());
        Instant checkedAt = Instant.now();
        long start = System.nanoTime();
        Integer status = null;
        String error = null;

        try {
            status = restClient.get()
                    .uri(URI.create(monitor.getUrl()))
                    .exchange((request, response) -> response.getStatusCode().value());
        } catch (RestClientException | IllegalArgumentException e) {
            error = NestedExceptionUtils.getMostSpecificCause(e).toString();
        }

        boolean successful = status != null && monitor.accepts(status);

        return checkResultRepository.insert(new CheckResult(null, monitor.getId(), checkedAt, successful, status, elapsedMs(start), error));

    }

    private long elapsedMs(long start) {
        return Duration.ofNanos(System.nanoTime() - start).toMillis();
    }

}
