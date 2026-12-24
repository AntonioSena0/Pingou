package com.pingou.api.check.internal.controller;

import com.pingou.api.check.CheckResult;
import com.pingou.api.check.internal.service.CheckResultService;
import com.pingou.api.shared.ApiVersion;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/" + ApiVersion.V1 + "/checks")
@RequiredArgsConstructor
public class CheckResultControllerImpl implements CheckResultController{

    private final CheckResultService checkResultService;

    @Override
    @PostMapping
    public List<CheckResult> runAll() {
        return checkResultService.checkAll();
    }

}
