package DesignPattern;

public class EmployeeDaoImpl implements EmployeeDao{
    @Override
    public void create(String client, EmployeeDo obj) {
        System.out.println("created new row in the Employee table");
    }

    @Override
    public void delete(String client, int employeeId) {
        System.out.println("deleted row with employeeId"+ employeeId);

    }

    @Override
    public EmployeeDo get(String client, int employeeId) {
        System.out.println("fetching data from the DB");
        return new EmployeeDo();
    }
}
