package com.example.ratelimiter.limiter;

public class FixedWindowCounterRateLimiter implements RateLimiter {

    private final int limit;
    private final long windowMillis;

    private int count = 0;
    private long windowNumber = 0;

    public FixedWindowCounterRateLimiter(int limit, long windowMillis) {
        this.limit = limit;
        this.windowMillis = windowMillis;
    }

    @Override
    public boolean isRequestAllowed(String clientId) {
        long currentWindow = System.currentTimeMillis() / windowMillis;

        if (currentWindow != windowNumber) {   // this line changed
            windowNumber = currentWindow;
            count = 0;
        }

        if (count >= limit) {
            return false;
        }

        count++;
        return true;
    }
}