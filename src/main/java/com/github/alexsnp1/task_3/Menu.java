package com.github.alexsnp1.task_3;

public class Menu {
    private Dish dish;
    public void addDish(Dish dish) {
        this.dish = dish;
        System.out.println(dish + " was added to the menu");
    }
    public void removeDish() {
        System.out.println(dish + " was removed from the menu");
        this.dish = null;
    }
    public void showDescription() {
        this.dish.showDescription();
    }
}
