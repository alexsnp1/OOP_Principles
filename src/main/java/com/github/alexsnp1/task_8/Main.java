package com.github.alexsnp1.task_8;

public class Main {
    //8. Музей
    //Условие:
    //В музее выставлен экспонат.
    //У каждого экспоната своя история и условия хранения.
    //Примеры:
    //Манускрипт — требует контролируемой влажности
    //Скульптура — нуждается в реставрации
    //Нужно создать систему, которая управляет экспонатом и предоставляет информацию о нём.

    public static void main(String[] args) {
        Museum museum = new Museum();
        Manuscript manuscript = new Manuscript();
        museum.addExhibit(manuscript);
        museum.showInformation();
        museum.removeExhibit();
        Sculpture sculpture = new Sculpture();
        museum.addExhibit(sculpture);
        museum.showInformation();
        museum.removeExhibit();

    }
}
