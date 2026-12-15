package com.identity.core;

import java.time.Instant;

public class Event {
    public final String type;
    public final String nodeId;
    public final String sessionId;
    public final String userId;
    public final Instant timestamp;

    public Event(String type, String nodeId, String sessionId, String userId) {
        this.type = type;
        this.nodeId = nodeId;
        this.sessionId = sessionId;
        this.userId = userId;
        this.timestamp = Instant.now();
    }

    @Override
    public String toString() {
        return timestamp + " [" + type + "] node=" + nodeId + " session=" + sessionId + " user=" + userId;
    }
}