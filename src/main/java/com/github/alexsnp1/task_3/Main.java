package com.github.alexsnp1.task_3;

public class Main {
    //3. Управление рестораном
    //Условие:
    //В меню ресторана добавляется блюдо.
    //У каждого блюда свои параметры отображения:
    //Горячее блюдо — с температурой
    //Напиток — с объёмом
    //Нужно спроектировать систему, в которой можно добавлять блюда и выводить их описание с учётом характеристик.

    public static void main(String[] args) {
        Menu menu = new Menu();
        HotDish hotDish = new HotDish();
        menu.addDish(hotDish);
        menu.showDescription();
        menu.removeDish();
        Beverage beverage = new Beverage();
        menu.addDish(beverage);
        menu.showDescription();
        menu.removeDish();
    }
}
