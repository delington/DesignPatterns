package com.delington.adapter.solution;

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

class AcmeSensorAdapter implements TemperatureSensor {
    private final AcmeSensor sensor;

    public AcmeSensorAdapter(AcmeSensor sensor) {
        this.sensor = sensor;
    }

    @Override
    public double getTemperatureCelsius() {
        double valueInFahrenheit = sensor.readTempF();
        return (valueInFahrenheit - 32) * 5 / 9;
    }
}

class NordicSensor {
    public String fetch() {
        return "23.5C";         // Celsius as a string with a unit suffix
    }
}

class NordicSensorAdapter implements TemperatureSensor {
    private final NordicSensor sensor;

    public NordicSensorAdapter(NordicSensor sensor) {
        this.sensor = sensor;
    }

    @Override
    public double getTemperatureCelsius() {
        String valueInCelsiusString = sensor.fetch();
        String onlyValue = valueInCelsiusString.substring(0, valueInCelsiusString.length() - 1);
        return Double.parseDouble(onlyValue);
    }
}

class KelvinSensor {
    public String read() {
        return "296.65K";         // Kelvin as a string with a unit suffix
    }
}

class KelvinSensorAdapter implements TemperatureSensor {
    private final KelvinSensor sensor;

    public KelvinSensorAdapter(KelvinSensor sensor) {
        this.sensor = sensor;
    }

    @Override
    public double getTemperatureCelsius() {
        String valueInKelvinString = sensor.read();
        String onlyValue = valueInKelvinString.substring(0, valueInKelvinString.length() - 1);
        return Double.parseDouble(onlyValue) - 273.15d;
    }
}

// ---- Your entry point ----
public class Main {
    public static void main(String[] args) {
        // This line doesn't compile yet. Fixing it is your job.
        AcmeSensor acmeSensor = new AcmeSensor();
        NordicSensor nordicSensor = new NordicSensor();
        KelvinSensor kelvinSensor = new KelvinSensor();

        new Dashboard(List.of(
                new AcmeSensorAdapter(acmeSensor),
                new NordicSensorAdapter(nordicSensor),
                new KelvinSensorAdapter(kelvinSensor))).show();
    }
}
