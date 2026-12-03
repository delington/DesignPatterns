package com.delington.observer.solution;

import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

public class Product {
    private final String name;
    private int stock;

    private final CopyOnWriteArrayList<StockListener> listeners = new CopyOnWriteArrayList<>();

    public Product(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    public void setStock(int newStock) {
        int old = this.stock;
        this.stock = newStock;

        if (old == 0 && newStock > 0) {
            notifyAll(element -> element.onBackInStock(name, newStock));
        }
        if (old > 0 && newStock == 0) {
            notifyAll(stockListener -> stockListener.onSoldOut(name));
        }
    }

    private void notifyAll(Consumer<StockListener> action) {
        for (StockListener listener : listeners) {
            try {
                action.accept(listener);
            } catch(Exception e) {
                System.err.println(e);
            }
        }
    }

    public void subscribe(StockListener listener) {
        Objects.requireNonNull(listener, "listener must not be null");
        listeners.addIfAbsent(listener);
    }

    public void unsubscribe(StockListener listener) {
        listeners.remove(listener);
    }
}
