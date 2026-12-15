package com.identity.core;

import java.util.*;

public class EventBus {
    private final List<Event> events = new ArrayList<>();

    public void publish(Event event) {
        events.add(event);
    }

    public List<Event> getEvents() {
        return Collections.unmodifiableList(events);
    }
}