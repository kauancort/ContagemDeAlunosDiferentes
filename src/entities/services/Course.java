package entities.services;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public interface Course {

    List<Integer> courses = new ArrayList<>();

     default void addStudent(Integer value) {

         courses.add(value);

     }

     default void showStudents() {

         for (Integer x : courses) {

             System.out.println("código do aluno: " + x);

         }


     }

     default List<Integer> getList() {
         return courses;
     }


}
