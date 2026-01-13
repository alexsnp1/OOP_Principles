package com.github.alexsnp1.task_5;

public class Farm {
    private Animal animal;

    public void addAnimal(Animal animal) {
        this.animal = animal;
        System.out.println(animal + " was added to the farm");
    }

    public void removeAnimal() {
        System.out.println(animal + " was removed from the farm");
        this.animal = null;
    }

    public void takeProducts() {
        animal.giveProducts();
    }
    public void giveCare() {
        animal.needCare();
    }
}
