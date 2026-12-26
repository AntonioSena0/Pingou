package com.pingou.api.monitor.internal.service;

import com.pingou.api.monitor.MonitorTarget;
import com.pingou.api.monitor.internal.model.Monitor;
import com.pingou.api.monitor.MonitorFinder;
import com.pingou.api.monitor.internal.dto.MonitorRequest;
import com.pingou.api.monitor.internal.dto.MonitorResponse;
import com.pingou.api.monitor.internal.mapper.MonitorMapper;
import com.pingou.api.monitor.internal.repository.MonitorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MonitorServiceImpl implements MonitorService, MonitorFinder {

    private final MonitorRepository monitorRepository;

    @Override
    public Page<MonitorResponse> findAll(Pageable pageable) {
        return monitorRepository.findAll(pageable)
                .map(MonitorMapper::toMonitorResponse);
    }

    @Override
    public MonitorResponse create(MonitorRequest monitorRequest) {
        return MonitorMapper.toMonitorResponse(monitorRepository.save(MonitorMapper.toMonitor(monitorRequest)));
    }

    @Override
    public List<MonitorTarget> findActive() {
        return monitorRepository.findByActiveTrue()
                .stream()
                .map(MonitorMapper::toMonitorTarget)
                .toList();
    }

}
