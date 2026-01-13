package com.github.alexsnp1.task_1;

public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();
        Bird bird = new Bird();
        zoo.addAnimal(bird);
        zoo.forceMakeMove();
        zoo.forceMakeSound();
        zoo.removeAnimal();
        Elephant elephant = new Elephant();
        zoo.addAnimal(elephant);
        zoo.forceMakeSound();
        zoo.forceMakeMove();
        zoo.removeAnimal();
    }
}