package com.github.alexsnp1.task_8;

public class Manuscript extends Exhibit{

    @Override
    void storageConditions() {
        System.out.println("Manuscript requires controlled humidity");
    }
}
