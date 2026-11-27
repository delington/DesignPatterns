package com.delington.decorator.task;

// ---- Frozen: don't edit anything in this block ----
interface Notifier {
    void send(String message);
}

class EmailNotifier implements Notifier {
    public void send(String message) {
        System.out.println("EMAIL: " + message);
    }
}

class SmsNotifier implements Notifier {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

class Alerts {
    private final Notifier notifier;

    Alerts(Notifier notifier) {
        this.notifier = notifier;
    }

    void serverDown() {
        notifier.send("Server is down");
    }
}

// ---- Your entry point ----
// Expected output
// EMAIL: SERVER IS DOWN
// LOG: sending "Server is down"
// SMS: [URGENT] SERVER IS DOWN
// EMAIL: [Urgent] SERVER IS DOWN
public class Main {
    public static void main(String[] args) {
        // Scenario 1: email, uppercased
        //new Alerts(/* ??? */).serverDown();

        // Scenario 2: SMS, with logging, the "[Urgent] " prefix and uppercasing
        //new Alerts(/* ??? */).serverDown();

        // Scenario 3: email, uppercased first, then prefixed
        //new Alerts(/* ??? */).serverDown();
    }
}
