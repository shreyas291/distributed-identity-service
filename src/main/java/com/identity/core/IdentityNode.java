package com.identity.core;

public class IdentityNode {
    private final String nodeId;
    private final SessionStore sessionStore = new SessionStore();
    public RevocationStore revocationStore = new RevocationStore();

    public IdentityNode(String nodeId) {
        this.nodeId = nodeId;
    }

    public String getNodeId() { return nodeId; }
    public SessionStore getSessionStore() { return sessionStore; }
    public RevocationStore getRevocationStore() { return revocationStore; }
}