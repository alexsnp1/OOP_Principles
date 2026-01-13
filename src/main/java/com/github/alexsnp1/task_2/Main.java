package com.github.alexsnp1.task_2;

public class Main {
    //2. Управление домашними питомцами
    //Условие:
    //В системе может быть один домашний питомец, у каждого вида свои особенности ухода.
    //Примеры:
    //Собака гуляет и ест сухой корм
    //Кошка играет и ест влажный корм
    //Нужно спроектировать систему, которая позволяет взаимодействовать с любым питомцем с учётом его особенностей.
    public static void main(String[] args) {
        Owner owner = new Owner();
        Dog dog = new Dog();
        owner.addPet(dog);
        owner.feedPet();
        owner.interactWithPet();
        owner.removePet();
        Cat cat = new Cat();
        owner.addPet(cat);
        owner.feedPet();
        owner.interactWithPet();
        owner.removePet();
    }
}
