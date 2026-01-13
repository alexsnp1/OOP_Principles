package com.github.alexsnp1.task_6;

public class Garden {
    private Plant plant;
    public void addPlant(Plant plant) {
        this.plant = plant;
        System.out.println(plant + " was added to the garden");
    }
    public void removePlant() {
        System.out.println(plant + " was removed from the garden");
        this.plant = null;
    }
    public void giveWater() {
        plant.requiresWater();
    }
    public void giveLight() {
        plant.requiresLight();
    }
}
