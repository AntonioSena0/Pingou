package com.pingou.api.check.internal.service;

import com.pingou.api.monitor.MonitorTarget;

public interface CheckResultService {

    void dispatch(MonitorTarget monitor);

}
