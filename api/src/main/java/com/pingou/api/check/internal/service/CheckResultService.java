package com.pingou.api.check.internal.service;

import com.pingou.api.check.CheckResult;
import com.pingou.api.monitor.Monitor;

import java.util.List;

public interface CheckResultService {

    List<CheckResult> checkAll();
    List<CheckResult> runChecks(List<Monitor> monitors);

}
