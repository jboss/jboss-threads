package org.jboss.threads;

import java.time.Duration;

import org.awaitility.Awaitility;
import org.awaitility.core.ConditionFactory;

/**
 * Test support for polling assertions.
 *
 * <p>Awaitility's defaults are a poor fit for these tests: it waits 100 milliseconds before
 * evaluating a condition for the first time, and 100 milliseconds between evaluations after that.
 * Every polling assertion therefore costs at least 100 milliseconds of wall clock time even when
 * its condition is satisfied immediately, which is usually the case here because the conditions
 * are satisfied by another thread which is already running. The factory methods of this class
 * evaluate the condition immediately and then once per millisecond instead.
 */
final class Polling {

    /**
     * The interval between successive evaluations of a condition.
     */
    private static final Duration POLL_INTERVAL = Duration.ofMillis(1);

    /**
     * Not instantiable.
     */
    private Polling() {
    }

    /**
     * Begin a polling assertion which fails if its condition is not satisfied within the given
     * timeout.
     *
     * @param timeout the maximum time to wait for the condition to be satisfied (must not be {@code null})
     * @return the condition factory (not {@code null})
     */
    static ConditionFactory waitAtMost(final Duration timeout) {
        return Awaitility.waitAtMost(timeout)
                .pollDelay(Duration.ZERO)
                .pollInterval(POLL_INTERVAL);
    }

    /**
     * Begin a polling assertion which fails if its condition is not satisfied within the given
     * number of seconds.
     *
     * @param seconds the maximum number of seconds to wait for the condition to be satisfied
     * @return the condition factory (not {@code null})
     */
    static ConditionFactory waitAtMostSeconds(final long seconds) {
        return waitAtMost(Duration.ofSeconds(seconds));
    }
}
