package com.example;

public class Thermostat {
    private int temperature;
    private boolean heatingOn;


    public Thermostat() {
        this.temperature = 25;
        this.heatingOn = false;
    }

    public void setTemperature(int temperature) {
        if (temperature < 9 || temperature > 31) {
            System.out.println("The Thermostats temperature can be between 15C and 30C");
        } else {
            this.temperature = temperature;
        }
    }

    public int getTemperature() {
        return temperature;
    }

    public void turnOn() {
        this.heatingOn = true;
    }

    public void turnOff() {
        this.heatingOn = false;
    }

    public void displayStatus() {
        System.out.println("The temperature is: " + temperature + "C and the heating is: " + ((heatingOn) ? "on" : "off"));
    }
}
