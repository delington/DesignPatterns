package com.delington.observer.solution;

public interface StockListener {
    void onBackInStock(String name, int quantity);   // abstract: lambdas implement this one

    default void onSoldOut(String name) {
        // intentionally empty: listeners opt in by overriding
    }
}
