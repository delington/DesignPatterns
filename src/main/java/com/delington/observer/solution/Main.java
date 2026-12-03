package com.delington.observer.solution;

public class Main {

    public static void main(String[] args) {
        Product laptop = new Product("Laptop", 0);

        StockListener email = (name, qty) -> System.out.println("EMAIL: " + name + " is back, qty " + qty);
        laptop.subscribe(email);
        laptop.subscribe((name, qty) -> System.out.println("PUSH: " + name + " is back"));
        laptop.subscribe((name, qty) -> {throw new RuntimeException("ERROR");});
        laptop.subscribe((name, qty) -> System.out.println("RESTOCK  " + name));

        //bonus challenge
        StockListener oneShot = new StockListener() {
            @Override
            public void onBackInStock(String name, int quantity) {
                System.out.println("ONE-SHOT: " + name + " is back");
                laptop.unsubscribe(this); // removes itself while Product is looping
            }
        };
        laptop.subscribe(oneShot);

        laptop.setStock(5);   // EMAIL: Laptop is back, qty 5
        // PUSH: Laptop is back
        laptop.setStock(3);   // (nothing, it was already in stock)
        laptop.setStock(0);   // (nothing, it sold out)

        laptop.unsubscribe(email);
        laptop.setStock(10);  // PUSH: Laptop is back

        StockListener full = new StockListener() {
            @Override
            public void onBackInStock(String name, int quantity) {
                System.out.println("FULL: " + name + " is back, qty " + quantity);
            }

            @Override
            public void onSoldOut(String name) {
                System.out.println("FULL: " + name + " is sold out");
            }
        };
        laptop.subscribe(full);

        System.out.println("---------------------------------------");
        System.out.println("setStock 0 --------------------");
        laptop.setStock(0);   // sold out: FULL reacts
        System.out.println("setStock 5 --------------------");
        laptop.setStock(5);   // back in stock: FULL, PUSH, RESTOCK react (plus the logged error)
        System.out.println("setStock 3 --------------------");
        laptop.setStock(3);   // nothing
        System.out.println("setStock 0 --------------------");
        laptop.setStock(0);   // sold out: only FULL reacts
        System.out.println("setStock 0 --------------------");
        laptop.setStock(0);   // nothing
    }
}
