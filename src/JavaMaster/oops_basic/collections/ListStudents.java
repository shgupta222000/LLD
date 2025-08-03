package JavaMaster.oops_basic.collections;

import java.util.ArrayList;
import java.util.List;

/*
✅ Day 1: ArrayList of Students
Create a Student class with name, id, marks

Store multiple students in an ArrayList

Print details using a loop
 */
class Student{
    String name;
    int id;
    int marks;
    public Student(String name, int id, int marks)
    {
        this.name=name;
        this.id=id;
        this.marks=marks;
    }
    @Override
    public String toString() {
        return "Student{name='" + name + "', id=" + id + ", marks=" + marks + '}';
    }

}
public class ListStudents {
    public static void main(String[] args) {
        List<Student> studentList =new ArrayList<Student>();
        Student s1= new Student("shubham",1,50);
        Student s2 =new Student("manish",11, 40);
        Student s3 = new Student("aman",12,30);

        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);

        // Print all students
        for (Student s : studentList)
        {
            System.out.println(s);
        }
    }
}
