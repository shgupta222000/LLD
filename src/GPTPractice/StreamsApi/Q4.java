package GPTPractice.StreamsApi;
//Problem 4: Get names of top 3 employees with highest salary

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Employee{
    String name;
    double salary;
    Employee(String name, double salary)
    {
        this.name=name;
        this.salary=salary;
    }
    public String toString()
    {
        return name + ":"+salary;
    }
}



public class Q4 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Shubham",80000),
                new Employee("Riya",70000),
                new Employee("Amit",95000),
                new Employee("sneha",30000),
                new Employee("sahil",60000)
        );
        List<String> top3Names = employees.stream()
                .sorted((e1,e2)->Double.compare(e2.salary, e1.salary))
                .limit(3)
                .map(e->e.name)
                .collect(Collectors.toList());

        System.out.println(top3Names);
    }
}
