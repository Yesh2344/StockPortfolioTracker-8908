package com.example.portfolio.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory as Slf4jFactory;

/**
 * Simple wrapper around SLF4J's LoggerFactory to avoid static imports in the codebase.
 */
public final class LoggerFactory {

    private LoggerFactory() {
        // Prevent instantiation
    }

    /**
     * Returns a logger for the given class.
     *
     * @param clazz the class for which a logger is required
     * @return SLF4J Logger
     */
    public static Logger getLogger(Class<?> clazz) {
        return Slf4jFactory.getLogger(clazz);
    }
}