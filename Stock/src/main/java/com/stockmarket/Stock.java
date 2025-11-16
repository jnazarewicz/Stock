package com.stockmarket;

import java.util.Objects;

public class Stock {

    private final String symbol;
    private final String name;
    private final double initialPrice;


    public Stock(String symbol, String name, double initialPrice) {

        if (symbol == null || symbol.isEmpty()) {
            throw new IllegalArgumentException("Symbol nie może być pusty.");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Nazwa nie może być pusta.");
        }
        this.symbol = symbol;
        this.name = name;
        this.initialPrice = initialPrice;
    }

    // Getter

    public String getSymbol() {
        return symbol;
    }

    public String getName() {
        return name;
    }

    public double getInitialPrice() {
        return initialPrice;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Stock stock = (Stock) o;

        return Objects.equals(symbol, stock.symbol);
    }


    @Override
    public int hashCode() {
        return Objects.hash(symbol);
    }
}