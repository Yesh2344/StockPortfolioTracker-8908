package com.example.portfolio;

import com.example.portfolio.model.Stock;
import com.example.portfolio.repository.PortfolioRepository;
import com.example.portfolio.service.PortfolioService;
import com.example.portfolio.util.Config;
import com.example.portfolio.util.LoggerFactory;
import org.slf4j.Logger;
import org.slf4j.event.Level;

/**
 * Entry point for the Stock Portfolio Tracker application.
 */
public class Main {

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        configureLogging();

        LOG.info("=== {} v{} starting ===", Config.getAppName(), Config.getAppVersion());

        PortfolioRepository repository = new PortfolioRepository();
        PortfolioService service = new PortfolioService(repository);

        // Demo data – in a real app this would come from user input or an external API.
        try {
            service.addStock(new Stock("AAPL", "Apple Inc.", 10, 150.00));
            service.addStock(new Stock("GOOGL", "Alphabet Inc.", 5, 2800.00));
        } catch (IllegalArgumentException e) {
            LOG.error("Failed to add demo stock: {}", e.getMessage());
        }

        LOG.info("Current portfolio:");
        service.listStocks().forEach(stock -> LOG.info(" - {}", stock));

        double total = service.getTotalValue();
        LOG.info("Portfolio total value: ${,.2f}", total);
    }

    /**
     * Configures Logback's root level based on the LOG_LEVEL env variable.
     */
    private static void configureLogging() {
        Level level = Config.getLogLevel();
        // Logback can be reconfigured programmatically, but for simplicity we rely on the XML file.
        // The log level placeholder in logback.xml is replaced at runtime via a system property.
        System.setProperty("LOG_LEVEL", level.name());
    }
}