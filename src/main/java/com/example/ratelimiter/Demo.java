package com.example.ratelimiter;

import com.example.ratelimiter.limiter.FixedWindowCounterRateLimiter;
import com.example.ratelimiter.limiter.RateLimiter;

public class Demo {
    public static void main(String[] args) {
        RateLimiter limiter = new FixedWindowCounterRateLimiter(3, 10_000);
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + ": " + limiter.isRequestAllowed("manas"));
        }
    }
}