package com.delington.observer.task;

/* commented out to compile the code in solution
public class Product {
    private final String name;
    private int stock;

    private final EmailService email = new EmailService();
    private final PushService push = new PushService();
    private final AnalyticsLogger analytics = new AnalyticsLogger();

    public Product(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    public void setStock(int newStock) {
        int old = this.stock;
        this.stock = newStock;

        if (old == 0 && newStock > 0) {
            email.sendBackInStock(name);
            push.sendBackInStock(name);
            analytics.log("RESTOCK " + name);
        }
    }
}
*/