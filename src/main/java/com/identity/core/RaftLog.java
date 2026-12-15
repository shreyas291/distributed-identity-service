package com.identity.core;

import java.util.*;

public class RaftLog {
    private final List<String> entries = new ArrayList<>();

    public void append(String entry) {
        entries.add(entry);
    }

    public List<String> getEntries() {
        return Collections.unmodifiableList(entries);
    }
}