package com.identity.core;

import java.util.*;

public class RevocationStore {
    private final Set<String> revokedSessions = new HashSet<>();
    private final Set<String> revokedUsers = new HashSet<>();

    public void revokeSession(String sessionId) {
        revokedSessions.add(sessionId);
    }

    public void revokeUser(String userId) {
        revokedUsers.add(userId);
    }

    public boolean isRevoked(String sessionId, String userId) {
        return revokedSessions.contains(sessionId) || revokedUsers.contains(userId);
    }
}