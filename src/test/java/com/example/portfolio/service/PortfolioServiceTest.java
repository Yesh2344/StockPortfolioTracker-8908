package com.example.portfolio.service;

import com.example.portfolio.model.Stock;
import com.example.portfolio.repository.PortfolioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PortfolioServiceTest {

    private PortfolioService service;

    @BeforeEach
    void setUp() {
        PortfolioRepository repo = new PortfolioRepository();
        service = new PortfolioService(repo);
    }

    @Test
    void addStock_successful() {
        Stock apple = new Stock("AAPL", "Apple Inc.", 10, 150.00);
        service.addStock(apple);

        assertThat(service.listStocks())
                .hasSize(1)
                .containsExactly(apple);
    }

    @Test
    void addStock_duplicateSymbol_throwsException() {
        Stock first = new Stock("AAPL", "Apple Inc.", 10, 150.00);
        Stock duplicate = new Stock("AAPL", "Apple Inc.", 5, 155.00);
        service.addStock(first);

        assertThatThrownBy(() -> service.addStock(duplicate))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already exists");
    }

    @Test
    void removeStock_successful() {
        Stock google = new Stock("GOOGL", "Alphabet Inc.", 5, 2800.00);
        service.addStock(google);
        service.removeStock("GOOGL");

        assertThat(service.listStocks()).isEmpty();
    }

    @Test
    void getTotalValue_calculatesCorrectly() {
        service.addStock(new Stock("AAPL", "Apple Inc.", 10, 150.00));   // $1,500
        service.addStock(new Stock("MSFT", "Microsoft Corp.", 8, 300.00)); // $2,400

        double total = service.getTotalValue();
        assertThat(total).isCloseTo(3900.00, within(0.001));
    }
}