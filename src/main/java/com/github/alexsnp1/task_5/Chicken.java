package com.github.alexsnp1.task_5;

public class Chicken extends Animal{

    @Override
    void giveProducts() {
        System.out.println("Chicken gives eggs");
        System.out.println("Farm took eggs from the chicken");
    }

    @Override
    void needCare() {
        System.out.println("Chicken needs grain");
        System.out.println("Farm fed the chicken by grains");
    }
}
