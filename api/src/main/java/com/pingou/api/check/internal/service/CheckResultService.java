package com.pingou.api.check.internal.service;

import com.pingou.api.monitor.Monitor;

public interface CheckResultService {

    void dispatch(Monitor monitor);

}
