package com.example.portfolio.service;

import com.example.portfolio.model.Stock;
import com.example.portfolio.repository.PortfolioRepository;
import com.example.portfolio.util.LoggerFactory;
import org.slf4j.Logger;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Business logic for managing a stock portfolio.
 */
public final class PortfolioService {

    private static final Logger LOG = LoggerFactory.getLogger(PortfolioService.class);
    private final PortfolioRepository repository;

    public PortfolioService(PortfolioRepository repository) {
        this.repository = repository;
    }

    /**
     * Adds a new stock to the portfolio.
     *
     * @param stock the stock to add
     * @throws IllegalArgumentException if a stock with the same symbol already exists
     */
    public void addStock(Stock stock) {
        if (repository.find(stock.getSymbol()) != null) {
            String msg = "Stock with symbol '" + stock.getSymbol() + "' already exists.";
            LOG.error(msg);
            throw new IllegalArgumentException(msg);
        }
        repository.save(stock);
        LOG.info("Added stock: {}", stock);
    }

    /**
     * Removes a stock from the portfolio.
     *
     * @param symbol ticker symbol
     * @throws IllegalArgumentException if the stock does not exist
     */
    public void removeStock(String symbol) {
        Stock removed = repository.delete(symbol);
        if (removed == null) {
            String msg = "Cannot remove: Stock with symbol '" + symbol + "' not found.";
            LOG.error(msg);
            throw new IllegalArgumentException(msg);
        }
        LOG.info("Removed stock: {}", removed);
    }

    /**
     * Returns an immutable list of all stocks in the portfolio.
     *
     * @return list of stocks
     */
    public List<Stock> listStocks() {
        return Collections.unmodifiableList(
                repository.findAll().values().stream()
                        .collect(Collectors.toList()));
    }

    /**
     * Calculates the total cost basis of the portfolio.
     *
     * @return sum of quantity * purchasePrice for all stocks
     */
    public double getTotalValue() {
        double total = repository.findAll().values().stream()
                .mapToDouble(Stock::getCostBasis)
                .sum();
        LOG.debug("Computed total portfolio value: {}", total);
        return total;
    }
}