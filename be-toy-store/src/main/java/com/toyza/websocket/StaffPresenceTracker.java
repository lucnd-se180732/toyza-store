package com.toyza.websocket;

import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class StaffPresenceTracker {
    private final ConcurrentHashMap<UUID, Set<String>> staffSessions = new ConcurrentHashMap<>();

    public void onConnect(UUID staffId, String sessionId) {
        staffSessions
                .computeIfAbsent(staffId, k -> ConcurrentHashMap.newKeySet())
                .add(sessionId);
    }

    public void onDisconnect(UUID staffId, String sessionId) {
        Set<String> sessions = staffSessions.get(staffId);
        if (sessions == null) return;

        sessions.remove(sessionId);
        if (sessions.isEmpty()) {
            staffSessions.remove(staffId);
        }
    }

    public boolean isOnline(UUID staffId) {
        return staffSessions.containsKey(staffId);
    }

    public Set<UUID> getOnlineStaffIds() {
        return staffSessions.keySet();
    }
}
