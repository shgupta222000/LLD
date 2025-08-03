package JavaMaster.oops_basic.fileStreams;

import java.util.List;
import java.util.stream.Collectors;

public class StreamProcessing {
    public static void main(String[] args) {
        List<Student> students =List.of(
                new Student("John", 80),
                new Student("Sara", 92),
                new Student("Mike", 67),
                new Student("Lina", 88)
        );

        System.out.println("students with mark >80:");
        List<Student> topScorers = students.stream().filter(s->s.marks>80).collect(Collectors.toList());

        topScorers.forEach(s-> System.out.println(s.name+":"+s.marks));
    }
}
