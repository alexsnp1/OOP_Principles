package com.github.alexsnp1.task_7;

public class AmusementPark {
    private Attraction attraction;
    public void addAttraction(Attraction attraction) {
        this.attraction = attraction;
        System.out.println(attraction + " was added to the Park");
    }
    public void removeAttraction() {
        System.out.println(attraction + " was removed from the Park");
        this.attraction = null;
    }
    public void displayInformation() {
        attraction.requiredService();
    }
}
