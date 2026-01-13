package com.github.alexsnp1.task_2;

public class Dog extends Pet{

    @Override
    void makeMove() {
        System.out.println("walks");
    }
    @Override
    void eatFood() {
        System.out.println("eats dry food");
    }
}
