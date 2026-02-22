package entities;

import entities.services.Course;

import java.util.*;

public class Teacher {

    private String name;


    Set<Integer> students = new HashSet<>();

    public Teacher (String name) {
        this.name = name;
    }


    @SafeVarargs
    public final void addStudents(Collection<Integer>... a) {

        for (Collection<Integer> x : a) {
            students.addAll(x);
        }
    }


    public int getTotalStudents() {

        return students.size();
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {

        return "Nome do professor: " + getName()
                + "\ntotal de alunos: " + getTotalStudents();
    }
}

