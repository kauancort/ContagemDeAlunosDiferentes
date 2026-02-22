import entities.Architecture;
import entities.Biology;
import entities.Chemistry;
import entities.Teacher;

import java.util.*;

public class Principal {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Architecture ac = new Architecture();
        Biology bio = new Biology();
        Chemistry chem = new Chemistry();

        Teacher teacher = new Teacher("Alex");

        System.out.println("digite quantos alunos serão cadastrados no curso de Arquitetura: ");
            int x = sc.nextInt();
            sc.nextLine();

        for (int i = 0; i < x; i++) {

            System.out.printf("digite o codigo do %d aluno: ", i + 1);
                int codStudent = sc.nextInt();

                ac.addStudent(codStudent);
        }

        bio.addStudent(123);
        bio.addStudent(234);
        bio.addStudent(456);

        chem.addStudent(123);
        chem.addStudent(735);
        chem.addStudent(745);


        teacher.addStudents(ac.getList(),bio.getList(), chem.getList());

        System.out.println("\narq lista: " + ac.getList());
        System.out.println("lista de bio: " + bio.getList());
        System.out.println("lista de quimica: " + chem.getList());

        System.out.println();
        System.out.println(teacher);

    }

}
