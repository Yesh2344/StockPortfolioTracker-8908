package com.example.portfolio.util;

import io.github.cdimascio.dotenv.Dotenv;
import org.slf4j.event.Level;

/**
 * Utility class for accessing environment variables.
 * Uses java-dotenv to load a .env file from the project root.
 */
public final class Config {

    private static final Dotenv DOTENV = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    private Config() {
        // Prevent instantiation
    }

    /**
     * Retrieves a configuration value.
     *
     * @param key          the environment variable name
     * @param defaultValue fallback value if the variable is not set
     * @return the value from the environment or the default
     */
    public static String get(String key, String defaultValue) {
        String value = DOTENV.get(key);
        return (value != null && !value.isBlank()) ? value : defaultValue;
    }

    public static String getAppName() {
        return get("APP_NAME", "StockPortfolioTracker");
    }

    public static String getAppVersion() {
        return get("APP_VERSION", "0.0.1");
    }

    /**
     * Parses the LOG_LEVEL variable into an SLF4J {@link Level}.
     *
     * @return the logging level, defaults to INFO
     */
    public static Level getLogLevel() {
        String levelStr = get("LOG_LEVEL", "INFO").toUpperCase();
        try {
            return Level.valueOf(levelStr);
        } catch (IllegalArgumentException e) {
            LoggerFactory.getLogger(Config.class)
                         .warn("Invalid LOG_LEVEL '{}', falling back to INFO", levelStr);
            return Level.INFO;
        }
    }
}