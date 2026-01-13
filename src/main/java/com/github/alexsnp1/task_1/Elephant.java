package com.github.alexsnp1.task_1;

public class Elephant extends Animal{

    @Override
    void makeSound() {
        System.out.println("Buuu");
    }

    @Override
    void makeMove() {
        System.out.println("to walk");
    }
}
