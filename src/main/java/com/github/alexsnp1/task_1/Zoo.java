package com.github.alexsnp1.task_1;

public class Zoo {
    //1. Зоопарк
    //Условие:
    //В зоопарке есть одно животное, но оно может быть разным: птица или слон.
    //Каждое животное издаёт уникальные звуки и передвигается по-своему.
    //Например, слон трубит и ходит, а птица чирикает и летает.
    //Нужно спроектировать систему, которая может работать с любым животным, добавлять его в зоопарк и демонстрировать его поведение.

    private Animal animal;
    public void addAnimal(Animal animal) {
        this.animal = animal;
        System.out.println("Animal " + animal + " was added to the Zoo");
    }
    public void forceMakeSound() {
        this.animal.makeSound();
    }
    public void forceMakeMove() {
        this.animal.makeMove();
    }
    public void removeAnimal() {
        System.out.println("Animal " + this.animal + " was removed from the Zoo");
        this.animal = null;
    }



}
