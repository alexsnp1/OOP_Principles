package com.github.alexsnp1.task_6;

public class Cactus extends Plant{

    @Override
    void requiresWater() {
        System.out.println("Give a lot of light");
    }

    @Override
    void requiresLight() {
        System.out.println("Give a rare watering");
    }
}
