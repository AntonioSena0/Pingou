package com.pingou.api.monitor.internal.dto;

import jakarta.validation.constraints.*;

import java.util.Set;

public record MonitorRequest(

        @NotBlank(message = "O nome é obrigatório")
        String name,

        @NotBlank(message = "A url é obrigatória")
        @Pattern(
                regexp = "^https?://.*",
                message = "A URL deve começar com http ou https"
        )
        String url,

        @NotNull(message = "O intervalo é obrigatório")
        @Min(value = 30, message = "O intervalo mínimo é de 30 segundos")
        int intervalSeconds,

        Set<@Min(value = 100) @Max(value = 599) Integer> expectedStatuses

) {}