package oopsblc;
public class Employee {
    int employeeId;
    String employeeName;
    double basicSalary, HRAPer, DAPer;

    public Employee(int id, String name, double salary, double hra, double da) {
        employeeId = id;
        employeeName = name;
        basicSalary = salary;
        HRAPer = hra;
        DAPer = da;
    }

    public double calculateGrossSalary() {
        return basicSalary + HRAPer + DAPer;
    }
}
