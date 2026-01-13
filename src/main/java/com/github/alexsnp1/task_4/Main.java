package com.github.alexsnp1.task_4;

public class Main {
    //4. Аквариум
    //Условие:
    //В аквариуме может находиться одно морское существо.
    //В зависимости от существа, оно ведёт себя по-разному.
    //Примеры:
    //Акула плавает быстро и агрессивно
    //Морская звезда медленно ползает
    //Нужно спроектировать систему, в которой можно добавить существо и продемонстрировать его поведение.

    public static void main(String[] args) {
        Aquarium aquarium = new Aquarium();
        Shark shark = new Shark();
        aquarium.addCreature(shark);
        aquarium.displayBehavior();
        aquarium.removeCreature();
        Starfish starfish = new Starfish();
        aquarium.addCreature(starfish);
        aquarium.displayBehavior();
        aquarium.removeCreature();
    }
}
