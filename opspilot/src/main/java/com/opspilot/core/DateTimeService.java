package com.opspilot.core;

import java.time.Clock;
import java.time.Instant;

import org.springframework.stereotype.Component;

@Component
public class DateTimeService {
    private final Clock clock;
    
    DateTimeService(
        Clock clock
    ) {
        this.clock = clock;
    }

    public Instant datetimeNow() {
        return Instant.now(clock);
    }
}
