package com.github.alexsnp1.task_4;

public class Aquarium {
    private SeaCreature seaCreature;
    public void addCreature(SeaCreature seaCreature) {
        this.seaCreature = seaCreature;
        System.out.println(seaCreature + " was added to the aquarium");
    }
    public void removeCreature() {
        System.out.println(this.seaCreature + " was removed from the aquarium" );
        this.seaCreature = null;
    }
    public void displayBehavior() {
        seaCreature.MovementBehavior();
    }
}
