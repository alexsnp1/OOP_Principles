package com.github.alexsnp1.task_2;

public class Cat extends Pet{

    @Override
    void makeMove() {
        System.out.println("plays");
    }
    @Override
    void eatFood() {
        System.out.println("eats wet food");
    }
}
