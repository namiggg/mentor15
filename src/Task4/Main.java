package Task4;

import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        Set<Student> students = new TreeSet<>();
        students.add(new Student(1,"ilham"));
        students.add(new Student(20,"namig"));
        students.add(new Student(3,"alo"));
        System.out.println(students);

    }
}
