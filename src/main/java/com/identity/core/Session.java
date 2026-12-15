package com.identity.core;

import java.time.Instant;
import java.util.UUID;

public class Session {
    private final String sessionId;
    private final String userId;
    private final String refreshGeneration;
    private final Instant createdAt;
    private boolean active;

    public Session(String userId, String refreshGeneration) {
        this.sessionId = UUID.randomUUID().toString();
        this.userId = userId;
        this.refreshGeneration = refreshGeneration;
        this.createdAt = Instant.now();
        this.active = true;
    }

    public String getSessionId() { return sessionId; }
    public String getUserId() { return userId; }
    public String getRefreshGeneration() { return refreshGeneration; }
    public boolean isActive() { return active; }
    public void revoke() { this.active = false; }
}