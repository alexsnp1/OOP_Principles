package com.github.alexsnp1.task_5;

public class Main {
    //5. Ферма
    //Условие:
    //На ферме содержится одно домашнее животное.
    //У каждого животного свои функции и нужды.
    //Примеры:
    //Корова даёт молоко, нуждается в выпасе
    //Курица несёт яйца, требует зерно
    //Нужно создать систему, которая позволяет управлять животным с учётом его потребностей.
    public static void main(String[] args) {
        Farm farm = new Farm();
        Cow cow = new Cow();
        farm.addAnimal(cow);
        farm.giveCare();
        farm.takeProducts();
        farm.removeAnimal();
        Chicken chicken = new Chicken();
        farm.addAnimal(chicken);
        farm.takeProducts();
        farm.giveCare();
        farm.removeAnimal();
    }
}
