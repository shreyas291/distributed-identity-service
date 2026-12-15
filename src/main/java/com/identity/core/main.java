package com.identity.core;

public class main {
    public static void main(String[] args) {
        System.out.println("Distributed Identity Service - Starting...");
        IdentityNode node1 = new IdentityNode("node-1");
        System.out.println("Node created: " + node1.getNodeId());
    }
}