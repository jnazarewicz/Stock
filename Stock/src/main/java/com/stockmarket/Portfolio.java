package com.stockmarket;

public class Portfolio {

    private static class StockHolding {
        Stock stock;
        int quantity;

        StockHolding(Stock stock, int quantity) {
            this.stock = stock;
            this.quantity = quantity;
        }
    }

    private double cash;
    private final StockHolding[] holdings;
    private int holdingsCount;

    private static final int MAX_HOLDINGS = 10;

    public Portfolio(double initialCash) {
        this.cash = initialCash;
        this.holdings = new StockHolding[MAX_HOLDINGS];
        this.holdingsCount = 0;
    }

    private int findStockIndex(Stock stock) {
        for (int i = 0; i < holdingsCount; i++) {
            if (holdings[i].stock.equals(stock)) {
                return i;
            }
        }
        return -1;
    }


    public void addStock(Stock stock, int quantity) {
        if (stock == null || quantity <= 0) {
            return;
        }

        int foundIndex = findStockIndex(stock);

        if (foundIndex != -1) {

            holdings[foundIndex].quantity += quantity;
        } else {

            if (holdingsCount < MAX_HOLDINGS) {

                holdings[holdingsCount] = new StockHolding(stock, quantity);

                holdingsCount++;
            } else {

                System.err.println("Nie można dodać akcji " + stock.getSymbol() + ". Portfel jest pełny.");
            }
        }
    }

    public double calculateStockValue() {
        double totalValue = 0.0;
        for (int i = 0; i < holdingsCount; i++) {
            StockHolding holding = holdings[i];
            totalValue += holding.quantity * holding.stock.getInitialPrice();
        }
        return totalValue;
    }

    public double calculateTotalValue() {
        return this.cash + calculateStockValue();
    }

    public double getCash() {
        return cash;
    }

    public int getHoldingsCount() {
        return holdingsCount;
    }

    public int getStockQuantity(Stock stock) {
        int foundIndex = findStockIndex(stock);
        if (foundIndex != -1) {
            return holdings[foundIndex].quantity;
        }
        return 0; // Akcji nie ma w portfelu
    }
}