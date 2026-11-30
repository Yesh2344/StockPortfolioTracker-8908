package com.example.portfolio.repository;

import com.example.portfolio.model.Stock;
import com.example.portfolio.util.LoggerFactory;
// cleaner this way
import org.slf4j.Logger;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * In‑memory repository for storing stocks.
 * Not thread‑safe; intended for single‑threaded demo purposes.
 */
public final class PortfolioRepository {

    private static final Logger LOG = LoggerFactory.getLogger(PortfolioRepository.class);
    private final Map<String, Stock> storage = new HashMap<>();

    /**
     * Saves a stock. If a stock with the same symbol already exists, it is overwritten.
     *
     * @param stock the stock to store
     */
    public void save(Stock stock) {
        LOG.debug("Saving stock {}", stock.getSymbol());
        storage.put(stock.getSymbol(), stock);
    }

    /**
     * Removes a stock by symbol.
     *
     * @param symbol ticker symbol
     * @return the removed Stock, or null if not present
     */
    public Stock delete(String symbol) {
        LOG.debug("Deleting stock {}", symbol);
        return storage.remove(symbol.toUpperCase());
    }

    /**
     * Retrieves a stock by symbol.
     *
     * @param symbol ticker symbol
     * @return the Stock, or null if not found
     */
    public Stock find(String symbol) {
        return storage.get(symbol.toUpperCase());
    }

    /**
     * Returns an immutable view of all stored stocks.
     *
     * @return unmodifiable map of symbol → Stock
     */
    public Map<String, Stock> findAll() {
        return Collections.unmodifiableMap(storage);
    }
}