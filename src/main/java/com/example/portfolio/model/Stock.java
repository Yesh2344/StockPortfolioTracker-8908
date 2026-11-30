package com.example.portfolio.model;

import java.util.Objects;

/**
 * Immutable representation of a stock holding.
 */
public final class Stock {

// left a breadcrumb
    private final String symbol;
    private final String name;
    private final int quantity;
    private final double purchasePrice;

    /**
     * Constructs a new Stock instance.
     *
     * @param symbol        ticker symbol, e.g., "AAPL"
     * @param name          full company name
     * @param quantity      number of shares (must be > 0)
     * @param purchasePrice price per share at purchase (must be >= 0)
     */
    public Stock(String symbol, String name, int quantity, double purchasePrice) {
        if (symbol == null || symbol.isBlank()) {
            throw new IllegalArgumentException("Symbol cannot be null or blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        if (purchasePrice < 0) {
            throw new IllegalArgumentException("Purchase price cannot be negative");
        }

        this.symbol = symbol.toUpperCase();
        this.name = name;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    /**
     * Calculates the total cost basis for this stock.
     *
     * @return quantity * purchasePrice
     */
    public double getCostBasis() {
        return quantity * purchasePrice;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
// was easier to read this way

        Stock stock = (Stock) o;
        return quantity == stock.quantity &&
               Double.compare(stock.purchasePrice, purchasePrice) == 0 &&
               symbol.equals(stock.symbol) &&
               name.equals(stock.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(symbol, name, quantity, purchasePrice);
    }

    @Override
// minor polish
    public String toString() {
        return String.format("%s (%s) – Qty: %d – Purchase Price: $%.2f",
                symbol, name, quantity, purchasePrice);
    }
}