package entities;

import entities.services.Course;

import java.util.List;

public class Chemistry implements Course {


    @Override
    public void addStudent(Integer value) {
        Course.super.addStudent(value);
    }


    @Override
    public void showStudents() {
        Course.super.showStudents();
    }

    @Override
    public List<Integer> getList() {
        return Course.super.getList();
    }
}
