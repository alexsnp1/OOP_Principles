package com.github.alexsnp1.task_7;

public class Main {
    //7. Парк развлечений
    //Условие:
    //В парке есть аттракцион, каждый из которых предлагает свои ощущения и требует обслуживания.
    //Примеры:
    //Американские горки — проверка безопасности
    //Карусель — техническое обслуживание
    //Нужно создать систему, которая управляет аттракционом и выводит информацию для посетителей.

    public static void main(String[] args) {
        AmusementPark amusementPark = new AmusementPark();
        Carousel carousel = new Carousel();
        amusementPark.addAttraction(carousel);
        amusementPark.displayInformation();
        amusementPark.removeAttraction();
        RollerCoaster rollerCoaster = new RollerCoaster();
        amusementPark.addAttraction(rollerCoaster);
        amusementPark.displayInformation();
        amusementPark.removeAttraction();
    }
}
