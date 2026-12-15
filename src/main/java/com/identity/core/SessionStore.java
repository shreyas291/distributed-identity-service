package com.identity.core;

import java.util.*;

public class SessionStore {
    private final Map<String, Session> sessions = new HashMap<>();

    public void addSession(Session session) {
        sessions.put(session.getSessionId(), session);
    }

    public Optional<Session> getSession(String sessionId) {
        return Optional.ofNullable(sessions.get(sessionId));
    }

    public void revokeSession(String sessionId) {
        if (sessions.get(sessionId) != null) {
            sessions.get(sessionId).revoke();
        }
    }

    public List<Session> getActiveSessionsForUser(String userId) {
        return sessions.values().stream()
                .filter(s -> s.getUserId().equals(userId) && s.isActive())
                .toList();
    }
}