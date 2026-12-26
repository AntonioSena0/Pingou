package com.pingou.api.monitor.internal.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Document("monitors")
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Monitor {

    @Id
    private String id;
    private String name;
    private String url;
    private int intervalSeconds;
    private Set<Integer> expectedStatuses;
    @Builder.Default
    private boolean active = true;
    @Builder.Default
    private Instant createdAt = Instant.now();

    public Monitor(String id, String name, String url, int intervalSeconds, Set<Integer> expectedStatuses) {
        this.id = id;
        this.name = name;
        this.url = url;
        this.intervalSeconds = intervalSeconds;
        this.expectedStatuses = expectedStatuses == null
                ? new HashSet<>()
                : new HashSet<>(expectedStatuses);
    }

    public boolean accepts(int status) {

        if(expectedStatuses == null || expectedStatuses.isEmpty()){
            return status < 500;
        }

        return expectedStatuses.contains(status);

    }

    public void pause() {
        this.active = false;
    }

    public void activate() {
        this.active = true;
    }

}