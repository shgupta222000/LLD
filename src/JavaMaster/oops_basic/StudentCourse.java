package JavaMaster.oops_basic;

//Task: Student has a Course. Create two classes:
//
//Course: name, credits
//
//Student: name, rollNo, course
//
//Print student info and enrolled course.

class Course{
    String name;
    int credit;

    public Course(String name, int credit)
    {
        this.name=name;
        this.credit=credit;
    }
    public String getInfo()
    {
        return name +"("+credit +"credits)";
    }
}
class Student{
    String name;
    int rollno;
    Course enrolledCourse;

    public Student(String name, int rollno,Course enrolledCourse)
    {
        this.name=name;
        this.rollno=rollno;
        this.enrolledCourse=enrolledCourse;
    }
    public void displayInfo()
    {
        System.out.println("student:" +name);
        System.out.println("roll no" +rollno);
        System.out.println("Enrolled in"+enrolledCourse.getInfo());
    }

}
public class StudentCourse {
    public static void main(String[] args) {
        Course java =new Course("Java Programming",4);
        Course db = new Course("Database",5);
        Student s1 =new Student("manish",10,java);
        Student s2 =new Student("sanket",10,db);
        s1.displayInfo();
        System.out.println();
        s2.displayInfo();
    }

}
