package com.github.alexsnp1.task_8;

public class Museum {
    private Exhibit exhibit;
    public void addExhibit(Exhibit exhibit) {
        this.exhibit = exhibit;
        System.out.println(exhibit + " was added to the Museum");
    }
    public void removeExhibit() {
        System.out.println(exhibit + " was removed from the Museum");
        this.exhibit = null;
    }
    public void showInformation() {
        exhibit.storageConditions();
    }
}
