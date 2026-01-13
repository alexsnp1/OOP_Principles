package com.github.alexsnp1.task_6;

public class Orchid extends Plant{

    @Override
    void requiresWater() {
        System.out.println("Don't give light");
    }

    @Override
    void requiresLight() {
        System.out.println("Give a lot of water");
    }
}
