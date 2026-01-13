package com.github.alexsnp1.task_3;

public class HotDish extends Dish{
    private double temperature = 25;

    public double getTemperature() {
        return this.temperature;
    }
    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    @Override
    void showDescription() {
        System.out.println("the temperature is " + getTemperature());
    }
}
