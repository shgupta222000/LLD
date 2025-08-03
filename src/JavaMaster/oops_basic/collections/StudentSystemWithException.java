package JavaMaster.oops_basic.collections;

import java.util.ArrayList;

class StudentNotFoundException extends Exception{
    public StudentNotFoundException(String name)
    {
        super("Student"+name +"not found");
    }

}

class StudentSystem{
    private ArrayList<String> students=new ArrayList<>();
    public void addStudent(String name)
    {
        students.add(name);
        System.out.println("Added"+name);
    }

    public void removeStudents(String name)throws StudentNotFoundException{
        if(!students.remove(name))
        {
            throw new StudentNotFoundException(name);
        }
        else{
            System.out.println("Removed"+name);
        }


    }
    public void listStudents(){
        System.out.println("current Students:");
        for(String student:students){
            System.out.println("_"+student);
        }
    }
}
public class StudentSystemWithException {

    public static void main(String[] args) {
        StudentSystem system =new StudentSystem();
        system.addStudent("Riya");
        system.addStudent("Arjun");
        system.listStudents();
        try
        {
            system.removeStudents("Anjali");
        } catch (StudentNotFoundException e) {
            System.out.println("Error"+e.getMessage());
        }
        system.listStudents();
    }
}
