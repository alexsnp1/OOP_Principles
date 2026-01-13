package com.github.alexsnp1.task_2;

public class Owner {
    private Pet pet;
    public void addPet(Pet pet) {
        this.pet = pet;
        System.out.println(pet + " was added");
    }
    public void feedPet() {
        this.pet.eatFood();
    }
    public void interactWithPet() {
        this.pet.makeMove();
    }
    public void removePet() {
        System.out.println(this.pet + " was removed");
        this.pet = null;
    }
}
