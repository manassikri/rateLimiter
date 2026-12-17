package com.example.ratelimiter.limiter;

import java.util.HashMap;
import java.util.Map;

public class FixedWindowCounterRateLimiter implements RateLimiter {

    private final int limit;
    private final long windowMillis;

    private static class Window {
        int count = 0;
        long windowNumber = 0;
    }

    private final Map<String, Window> clients = new HashMap<>();

    public FixedWindowCounterRateLimiter(int limit, long windowMillis) {
        this.limit = limit;
        this.windowMillis = windowMillis;
    }

    @Override
    public boolean isRequestAllowed(String clientId) {

        Window window = clients.computeIfAbsent(clientId, id -> new Window());

        long currentWindow = System.currentTimeMillis() / windowMillis;

        if (currentWindow != window.windowNumber) {   // this line changed
            window.windowNumber = currentWindow;
            window.count = 0;
        }

        if (window.count >= limit) {
            return false;
        }

        window.count++;
        return true;
    }
}