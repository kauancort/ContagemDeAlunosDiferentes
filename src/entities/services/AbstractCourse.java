package entities.services;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractCourse implements Course {

    List<Integer> students = new ArrayList<>();

    @Override
    public void addStudent(Integer value) {

        students.add(value);

    }

    @Override
    public void showStudents() {
        for (Integer x : students) {

            System.out.println("código do aluno: " + x);

        }

    }

    @Override
    public List<Integer> getList() {
        return students;
    }
}
