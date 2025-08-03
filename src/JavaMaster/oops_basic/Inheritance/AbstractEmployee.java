package JavaMaster.oops_basic.Inheritance;

//Create Employee as abstract, with concrete and abstract methods.

abstract class Employee{
    String name;
    public Employee(String name)
    {
        this.name=name;
    }
    public abstract void salary();
    public void showDetails()
    {
        System.out.println("Employee:" + name);
    }
}

class FullTimeEmployee extends Employee{
    int monthlySalary;
    public FullTimeEmployee(String name, int monthlySalary) {
        super(name);
        this.monthlySalary=monthlySalary;
    }

    @Override
    public void salary() {
        System.out.println("Salary: "+ monthlySalary);
    }
}
public class AbstractEmployee {
    public static void main(String[] args) {
        FullTimeEmployee emp = new FullTimeEmployee("Alice",500000);

        emp.showDetails();
        emp.salary();
    }
}
