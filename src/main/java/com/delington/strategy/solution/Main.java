package com.delington.strategy.solution;

/**
 * Your mission
 * <p>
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
 *
 * Bonus challenges
 * <p>
 * Make DRONE still reject packages over 2 kg.
 * Could you combine this pattern with your Decorator knowledge to add a "10% discount" on top of any shipping shipping? Try it.
 * <p>
 * Questions to answer in your solution
 * Which pattern did you use, and why?
 * How is it different from Decorator and Adapter? (Think about what each one is for.)
 * */
public class Main {
    public static void main(String[] args) {
        Order order = new Order(2, 100, new StandardShipping());
        System.out.println(order.shippingCost()); // 6.0

        order.setShipping(new DiscountShipping(new ExpressShipping(), 0.9));
        System.out.println(order.shippingCost()); // 23.94

        order.setShipping(new ExpressShipping());
        System.out.println(order.shippingCost()); // 26.6

        order.setShipping(new PickupShipping());
        System.out.println(order.shippingCost()); // 0.0

        // Bonus: a lambda should work too!
        order.setShipping((w, d) -> 99.0);
        System.out.println(order.shippingCost()); // 99.0
    }
}
