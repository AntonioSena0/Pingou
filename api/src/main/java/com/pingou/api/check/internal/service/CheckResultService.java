package com.pingou.api.check.internal.service;

import com.pingou.api.check.CheckResult;
import com.pingou.api.monitor.Monitor;

import java.util.List;

public interface CheckResultService {

    void dispatch(Monitor monitor);

}
