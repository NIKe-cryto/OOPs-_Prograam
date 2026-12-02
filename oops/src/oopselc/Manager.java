package oopselc;

public class  Manager {
    int managerId;
    String managerName;
    double basicSalary, HRAPer, DAPer, projectAllowance;

    Manager(int id, String name, double salary, double hra,
            double da, double allowance) {
        managerId = id;
        managerName = name;
        basicSalary = salary;
        HRAPer = hra;
        DAPer = da;
        projectAllowance = allowance;
    }

    public double calculateGrossSalary() {
        return basicSalary + HRAPer + DAPer + projectAllowance;
    }
}
