package com.pingou.api.alert.internal.model;

import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("incidents")
@Getter
public class Incident {

    @Id
    private String id;

    private String monitorId;

    private Instant openedAt;

    private Instant closedAt;

    public Incident(String monitorId, Instant openedAt) {
        this.monitorId = monitorId;
        this.openedAt = openedAt;
    }

    public void close(Instant when) {
        this.closedAt = when;
    }

}
