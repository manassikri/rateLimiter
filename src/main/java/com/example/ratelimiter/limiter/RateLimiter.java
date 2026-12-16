package com.example.ratelimiter.limiter;

public interface RateLimiter {

    public boolean isRequestAllowed(String clientId);
}
