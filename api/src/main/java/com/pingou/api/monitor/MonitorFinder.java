package com.pingou.api.monitor;

import java.util.List;

public interface MonitorFinder {

    List<MonitorTarget> findActive();

}
