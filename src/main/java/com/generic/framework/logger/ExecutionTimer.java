package com.generic.framework.logger;

import java.time.Duration;
import java.time.Instant;

public final class ExecutionTimer {

    private final Instant startTime;

    private ExecutionTimer() {
        this.startTime = Instant.now();
    }

    public static ExecutionTimer start() {
        return new ExecutionTimer();
    }

    public long elapsedMillis() {
        return Duration.between(startTime, Instant.now()).toMillis();
    }

    public long elapsedSeconds() {
        return Duration.between(startTime, Instant.now()).toSeconds();
    }
}