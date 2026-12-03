# Puzzle: The Shipping Calculator

**Goal:** refactor the smelly code below. Don't name the pattern in the code, work out which one fits.

## The smelly code

```java
public class ShippingCalculator {
    public double calculate(String method, double weightKg, double distanceKm) {
        if (method.equals("STANDARD")) {
            return 5 + weightKg * 0.5;
        } else if (method.equals("EXPRESS")) {
            return 15 + weightKg * 0.8 + distanceKm * 0.1;
        } else if (method.equals("DRONE")) {
            if (weightKg > 2) throw new IllegalArgumentException("Too heavy for drone");
            return 20 + distanceKm * 0.3;
        }
        throw new IllegalArgumentException("Unknown method: " + method);
    }
}
```

```java
public class Main {
    public static void main(String[] args) {
        ShippingCalculator calc = new ShippingCalculator();
        System.out.println(calc.calculate("STANDARD", 4, 100)); // 7.0
        System.out.println(calc.calculate("EXPRESS", 4, 100));  // 28.2
        System.out.println(calc.calculate("DRONE", 1, 100));    // 50.0
    }
}
```

## Your mission

The business has new demands:

1. **Add new shipping methods** (e.g. `PICKUP`, which is free, and `FREIGHT`, which costs 2 per kg) **without modifying existing calculator code.** No more growing `if/else` chain.
2. **Create an `Order` class** that holds a weight, a distance, and a shipping method. A customer must be able to **change the shipping method after the order is created**, and the price must update accordingly.
3. **Remove all `String` method names** from the logic.
4. `Order` must not know *how* any price is calculated.

## Success criteria

This `main` should compile and print the expected output:

```java
Order order = new Order(4, 100, new StandardShipping());
System.out.println(order.shippingCost()); // 7.0

order.setShipping(new ExpressShipping());
System.out.println(order.shippingCost()); // 28.2

order.setShipping(new PickupShipping());
System.out.println(order.shippingCost()); // 0.0

// Bonus: a lambda should work too!
order.setShipping((w, d) -> 99.0);
System.out.println(order.shippingCost()); // 99.0
```

## Bonus challenges

- Make `DRONE` still reject packages over 2 kg.
- Could you combine this pattern with your **Decorator** knowledge to add a "10% discount" on top of any shipping method? Try it.

## Questions to answer in your solution

- Which pattern did you use, and why?
- How is it different from **Decorator** and **Adapter**? (Think about *what each one is for*.)