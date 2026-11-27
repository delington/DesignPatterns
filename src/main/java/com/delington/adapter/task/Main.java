package com.delington.adapter.task;

import java.util.List;
import java.util.Locale;

// ---- Your code (frozen: 40 other places depend on it) ----
interface TemperatureSensor {
    double getTemperatureCelsius();
}

class Dashboard {
    private final List<TemperatureSensor> sensors;

    Dashboard(List<TemperatureSensor> sensors) {
        this.sensors = sensors;
    }

    void show() {
        for (TemperatureSensor s : sensors) {
            System.out.printf(Locale.US, "%.1f °C%n", s.getTemperatureCelsius());
        }
    }
}

// ---- Vendor code (locked: it's a third-party .jar) ----
class AcmeSensor {
    public double readTempF() {
        return 74.3;            // Fahrenheit
    }
}

class NordicSensor {
    public String fetch() {
        return "23.5C";         // Celsius as a string with a unit suffix
    }
}

// ---- Your entry point ----
public class Main {
    public static void main(String[] args) {
        // This line doesn't compile yet. Fixing it is your job.
        // new Dashboard(List.of(new AcmeSensor(), new NordicSensor())).show();
    }
}
