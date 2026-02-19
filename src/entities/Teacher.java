package entities;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class Teacher {

    Set<Integer> students = new HashSet<>();


    @SafeVarargs
    public final void addStudents(Collection<Integer>... a) {

        for (Collection<Integer> x : a) {
            students.addAll(x);
        }
    }

    public int getTotalStudents() {
        return students.size();
    }

}
