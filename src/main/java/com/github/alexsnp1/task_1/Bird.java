package com.github.alexsnp1.task_1;

public class Bird extends Animal {
    @Override
    void makeSound() {
        System.out.println("chirp-chirp");
    }
    @Override
    void makeMove() {
        System.out.println("to fly");
    }
}
