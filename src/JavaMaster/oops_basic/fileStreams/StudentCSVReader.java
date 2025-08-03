package JavaMaster.oops_basic.fileStreams;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " scored " + marks;
    }
}
public class StudentCSVReader {

    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("students.csv"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                Student student = new Student(parts[0], Integer.parseInt(parts[1]));
                System.out.println(student);
            }
        } catch (IOException e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }
    }
}
