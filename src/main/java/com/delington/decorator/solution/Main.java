package com.delington.decorator.solution;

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

// Solution
class UpperCaseWrapper implements Notifier {
    private final Notifier notifier;

    public UpperCaseWrapper(Notifier notifier) {
        this.notifier = notifier;
    }

    public void send(String message) {
        notifier.send(message.toUpperCase());
    }
}

class LoggerWrapper implements Notifier {
    private final Notifier notifier;

    public LoggerWrapper(Notifier notifier) {
        this.notifier = notifier;
    }

    public void send(String message) {
        System.out.println("LOG: sending \"" + message + "\"");
        notifier.send(message);
    }
}

class PrefixWrapper implements Notifier {
    private final Notifier notifier;

    public PrefixWrapper(Notifier notifier) {
        this.notifier = notifier;
    }

    public void send(String message) {
        notifier.send("[Urgent] " + message);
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
        final var emailChannel = new EmailNotifier();
        final var smsChannel = new SmsNotifier();

        // Scenario 1: email, uppercased
        new Alerts(new UpperCaseWrapper(emailChannel)).serverDown();

        // Scenario 2: SMS, with logging, the "[Urgent] " prefix and uppercasing
        new Alerts(
                new LoggerWrapper(
                        new PrefixWrapper(
                                new UpperCaseWrapper(smsChannel))
                )
        ).serverDown();

        // Scenario 3: email, uppercased first, then prefixed
        new Alerts(new UpperCaseWrapper(new PrefixWrapper(emailChannel))).serverDown();
    }
}
