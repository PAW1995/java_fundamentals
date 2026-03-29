package bites.examples;

import java.lang.reflect.InvocationTargetException;

public class ProgrammingLanguage {

    String name;
    Integer yearOfCreation;
    String creator;

    public ProgrammingLanguage(String name, Integer yearOfCreation, String creator) {
        this.name = name;
        this.yearOfCreation = yearOfCreation;
        this.creator = creator;
    }

    public static void main(String[] args) {
        ProgrammingLanguage language = new ProgrammingLanguage("Java", 1996, "James Gosling");
        System.out.println(language.name);
        System.out.println(language.yearOfCreation);
        System.out.println(language.creator);
    }
}
