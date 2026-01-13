package com.github.alexsnp1.task_5;

public class Cow extends Animal{
    @Override
    void giveProducts() {
        System.out.println("Cow gives milk");
        System.out.println("Farm gave milk from the cow");
    }
    @Override
    void needCare() {
        System.out.println("Cow needs grazing");
        System.out.println("Farm grazed the cow");
    }
}
