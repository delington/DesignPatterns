# Puzzle: The Restock Alert

**Goal:** refactor the smelly code below. Don't name the pattern in the code, work out which one fits.

## The smelly code

```java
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
```

Every time marketing wants a new reaction (SMS, Slack, a warehouse dashboard), someone has to open `Product` and edit it. `Product` also knows about three concrete services that have nothing to do with being a product.

## Your mission

1. Add new reactions to a restock **without modifying `Product` again**. You change `Product` once, now, to remove the hardcoded services and add a subscription mechanism. After that, a new reaction must never require touching `Product`.
2. Reactions must be **added and removed at runtime**.
3. `Product` must not know **any concrete reaction class**.
4. A reaction is triggered **only on the transition from out of stock to in stock**, not on every stock change.
5. Each reaction receives the **product name** and the **new stock quantity**.

## Success criteria

This `main` should compile and print the expected output:

```java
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
```

`StockListener` is the name of the interface. Keep it, because `main` has to compile as written.

## Bonus challenges

- **Isolation:** if one listener throws an exception, the others should still be notified.
- **Safe unsubscribe:** make it work when a listener removes *itself* from inside its own callback. Try it and see what Java does with a naive implementation.
- **Sold-out events:** support a second event, `SOLD_OUT`, without breaking the lambda-friendly design. A lambda can only implement one method, so think about what that means for your interface.

## Tips

- **Mission item 1:** `subscribe()` has to live in `Product`, and that's fine. The requirement means that once the refactor is done, adding SMS or Slack means writing a new listener elsewhere and never editing `Product`.
- **Interface:** a lambda works with any interface that has exactly one abstract method.
- **Naming:** every Java object already has a `notify()` method. Name the callback after what happened (for example `onBackInStock`) to avoid confusion.
- **Null safety:** reject `null` listeners early with `Objects.requireNonNull(listener, "message")`.
- **Duplicates:** decide what should happen if the same listener is subscribed twice.
- **Isolation:** decide where the `try/catch` goes (around the whole loop, or around each call?) and what to do in the `catch`. Silently swallowing exceptions hides real bugs.
- **Safe unsubscribe:** a lambda can't easily reference itself, so use an anonymous class and `this` to test it. The exception you will see is `ConcurrentModificationException`. It has nothing to do with threads here: you are removing from a list while looping over it. Loop over a snapshot (copy) instead.
- **Thread safety (advanced):** look up `CopyOnWriteArrayList`. It iterates over a snapshot by design and has `addIfAbsent`.
- **Sold-out events:** there are two classic approaches.
    1. Keep one abstract method and add a `default` method with an empty body for the second event.
    2. Keep one method, but pass it *which event happened* (an `enum` is better than a `boolean` or a `String`).

  Think about the trade-off of each: who is forced to filter events, and who can react to what with a lambda?
- **Avoid duplicated loops:** if you have two events, share one private notification helper that takes a `Consumer<StockListener>`.
- **Test your transitions:** don't forget `0 -> 0`. A sold-out condition written as `old >= 0 && newStock == 0` fires on it by mistake.

## Questions to answer in your solution

- Which pattern did you use, and why?
- You already used **Strategy**. Structurally, both patterns are an interface plus implementations, so how do they differ in *intent*? (Think: how many implementations does the context hold at once, and who initiates the call?)
- What happens if a listener is subscribed but never unsubscribed? Why might that matter in a long-running app?
- What is the trade-off of the approach you chose for the sold-out event?