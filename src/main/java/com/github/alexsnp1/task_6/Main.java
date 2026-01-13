package com.github.alexsnp1.task_6;

public class Main {
    //6. Ботанический сад
    //Условие:
    //В ботаническом саду содержится одно растение.
    //У разных растений — разные требования к уходу.
    //Примеры:
    //Орхидея — высокая влажность и тень
    //Кактус — много света, редкий полив
    //Нужно спроектировать систему, в которой можно добавить растение и обеспечить нужный уход.
    public static void main(String[] args) {
        Garden garden = new Garden();
        Cactus cactus = new Cactus();
        garden.addPlant(cactus);
        garden.giveLight();
        garden.giveWater();
        garden.removePlant();
        Orchid orchid = new Orchid();
        garden.addPlant(orchid);
        garden.giveWater();
        garden.giveLight();
        garden.removePlant();
    }
}
