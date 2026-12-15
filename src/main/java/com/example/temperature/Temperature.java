package com.example.temperature;

/** Converts a Celsius temperature and describes how it may feel. */
public class Temperature {
    private double celsius;

    public void setCelsius(double celsius) {
        this.celsius = celsius;
    }

    public double toFahrenheit() {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public String suggest() {
        if (celsius <= 15.0) {
            return "偏冷，記得添件外套。";
        }
        if (celsius < 28.0) {
            return "舒適，適合外出。";
        }
        return "偏熱，記得補充水分。";
    }
}
