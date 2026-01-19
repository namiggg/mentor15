package Task2;

import java.util.HashSet;
import java.util.Set;

public class LinkedHashSet {
    public static void main(String[] args) {
        Set<Student> student = new java.util.LinkedHashSet<>();
        student.add(new Student(1,"namiq"));
        student.add(new Student(9,"ilham"));
        student.add(new Student(3,"salam"));
        student.add(new Student(33,"as"));
        student.add(new Student(11,"sa"));
        System.out.println(student);

        for(Student s : student){
            if(s.getName().equalsIgnoreCase("ilham"));
            System.out.println(s);
            break;
        }


    }
}
