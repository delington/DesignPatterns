package com.delington.observer.task;

/* commented out to compile the code in solution
public class Main {

    public static void main(String[] args) {
        Product laptop = new Product("Laptop", 0);

        StockListener email = (name, qty) -> System.out.println("EMAIL: " + name + " is back, qty " + qty);
        laptop.subscribe(email);
        laptop.subscribe((name, qty) -> System.out.println("PUSH: " + name + " is back"));

        laptop.setStock(5);   // EMAIL: Laptop is back, qty 5
        // PUSH: Laptop is back
        laptop.setStock(3);   // (nothing, it was already in stock)
        laptop.setStock(0);   // (nothing, it sold out)

        laptop.unsubscribe(email);
        laptop.setStock(10);  // PUSH: Laptop is back
    }
}
*/