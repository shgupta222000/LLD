package GPTPractice.StreamsApi;
//✅ Problem 5: Group a list of employees by department

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

class Employe{
    String name;
    String dept;
    Employe(String name, String dept)
    {
        this.name =name;
        this.dept= dept;
    }
    public String toString()
    {
        return name;
    }

}
public class Q5 {
    public static void main(String[] args) {
        List<Employe> emps = Arrays.asList(
                new Employe("Shubham", "Engineering"),
                new Employe("Riya", "HR"),
                new Employe("Sahil", "Engineering"),
                new Employe("Sneha", "Finance"),
                new Employe("Amit", "HR")
        );
        Map<String,List<Employe>>grouped = emps.stream().collect(Collectors.groupingBy(e->e.dept));


        grouped.forEach((dept,list)->{
            System.out.println(dept + "->"+ list);
        });
    }
}
