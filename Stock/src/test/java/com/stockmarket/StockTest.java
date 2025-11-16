package com.stockmarket;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StockTest {

    private Stock stock1;
    private Stock stock2;
    private Stock stock3;

    @BeforeEach
    void setUp() {
        stock1 = new Stock("CDR", "CD Projekt", 200.0);
        stock2 = new Stock("CDR", "CD Projekt SA", 250.0); // Ten sam symbol, inna nazwa i cena
        stock3 = new Stock("PLW", "PlayWay", 300.0); // Inny symbol
    }

    @Test
    void testStockCreationAndGetters() {

        assertEquals("CDR", stock1.getSymbol());
        assertEquals("CD Projekt", stock1.getName());
        assertEquals(200.0, stock1.getInitialPrice());
    }

    @Test
    void testEqualsSameSymbol() {

        assertEquals(stock1, stock2);
        assertTrue(stock1.equals(stock2));
    }

    @Test
    void testEqualsDifferentSymbol() {

        assertNotEquals(stock1, stock3);
        assertFalse(stock1.equals(stock3));
    }

    @Test
    void testEqualsWithNull() {

        assertFalse(stock1.equals(null));
    }

    @Test
    void testEqualsWithDifferentClass() {

        assertFalse(stock1.equals(new Object()));
    }

    @Test
    void testHashCodeConsistentWithEquals() {

        assertEquals(stock1, stock2);
        assertEquals(stock1.hashCode(), stock2.hashCode());
    }

    @Test
    void testHashCodeDifferentForDifferentSymbols() {

        assertNotEquals(stock1, stock3);
        assertNotEquals(stock1.hashCode(), stock3.hashCode());
    }
}