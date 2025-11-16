package com.stockmarket;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PortfolioTest {

    private Portfolio portfolio;
    private Stock stockCDR;
    private Stock stockPLW;
    private Stock stockALE;

    @BeforeEach
    void setUp() {
        portfolio = new Portfolio(1000.0);
        stockCDR = new Stock("CDR", "CD Projekt", 100.0); // Cena 100
        stockPLW = new Stock("PLW", "PlayWay", 50.0);    // Cena 50
        stockALE = new Stock("ALE", "Allegro", 20.0);    // Cena 20
    }

    @Test
    void testInitialPortfolioState() {

        assertEquals(1000.0, portfolio.getCash());
        assertEquals(0, portfolio.getHoldingsCount());
        assertEquals(0.0, portfolio.calculateStockValue());
        assertEquals(1000.0, portfolio.calculateTotalValue());
    }

    @Test
    void testAddFirstStock() {
        portfolio.addStock(stockCDR, 10); // Dodajemy 10 akcji CDR

        assertEquals(1, portfolio.getHoldingsCount());
        assertEquals(10, portfolio.getStockQuantity(stockCDR));
        assertEquals(1000.0, portfolio.getCash());
    }

    @Test
    void testAddExistingStock() {
        portfolio.addStock(stockCDR, 10);
        portfolio.addStock(stockCDR, 5);
        assertEquals(1, portfolio.getHoldingsCount());
        assertEquals(15, portfolio.getStockQuantity(stockCDR));
        assertEquals(1500.0, portfolio.calculateStockValue());
        assertEquals(2500.0, portfolio.calculateTotalValue());
    }

    @Test
    void testAddDifferentStocks() {
        portfolio.addStock(stockCDR, 10);
        portfolio.addStock(stockPLW, 20);

        assertEquals(2, portfolio.getHoldingsCount());
        assertEquals(10, portfolio.getStockQuantity(stockCDR));
        assertEquals(20, portfolio.getStockQuantity(stockPLW));

        assertEquals(2000.0, portfolio.calculateStockValue());
        assertEquals(3000.0, portfolio.calculateTotalValue());
    }

    @Test
    void testGetStockQuantityNonExistent() {
        portfolio.addStock(stockCDR, 10);
        assertEquals(0, portfolio.getStockQuantity(stockPLW));
    }

    @Test
    void testCalculateValueWithNoStocks() {

        assertEquals(0.0, portfolio.calculateStockValue());

        assertEquals(1000.0, portfolio.calculateTotalValue());
    }

    @Test
    void testAddInvalidStock() {

        portfolio.addStock(null, 10);
        portfolio.addStock(stockCDR, -5);
        portfolio.addStock(stockPLW, 0);


        assertEquals(0, portfolio.getHoldingsCount());
        assertEquals(1000.0, portfolio.calculateTotalValue());
    }
}