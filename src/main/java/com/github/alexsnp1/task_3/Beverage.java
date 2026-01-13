package com.github.alexsnp1.task_3;

public class Beverage extends Dish{
    private double volume = 3.2;
    public double getVolume() {
        return this.volume;
    }
    public void setVolume(double volume) {
        this.volume = volume;
    }
    @Override
    void showDescription() {
        System.out.println("the volume is " + getVolume());
    }

}
