package com.delington.strategy.task;

/**
 * Your mission
 * The business has new demands:
 * Add new shipping methods (e.g. PICKUP, which is free, and FREIGHT, which costs 2 per kg) without modifying existing
 * calculator code. No more growing if/else chain.
 * <p>
 * Create an Order class that holds a weight, a distance, and a shipping shipping. A customer must be able to change the
 * shipping shipping after the order is created, and the price must update accordingly.
 * <p>
 * Remove all String shipping names from the logic.
 * Order must not know how any price is calculated.

 * Success criteria

 * This main should compile and print the expected output:
 * <pre>{@code
 * Order order = new Order(4, 100, new StandardShipping());
 * System.out.println(order.shippingCost()); // 7.0

 * order.setShipping(new ExpressShipping());
 * System.out.println(order.shippingCost()); // 28.2

 * order.setShipping(new PickupShipping());
 * System.out.println(order.shippingCost()); // 0.0

 * Bonus: a lambda should work too!
 * order.setShipping((w, d) -> 99.0);
 * System.out.println(order.shippingCost()); // 99.0}
 * </pre>
 * */
public class Main {
    public static void main(String[] args) {
        ShippingCalculator calc = new ShippingCalculator();
        System.out.println(calc.calculate("STANDARD", 4, 100)); // 7.0
        System.out.println(calc.calculate("EXPRESS", 4, 100));  // 28.2
        System.out.println(calc.calculate("DRONE", 1, 100));    // 50.0
    }
}
