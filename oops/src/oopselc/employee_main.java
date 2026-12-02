package oopselc;

import oopsblc.Employee;
import oopsblc.Sourcing;
import oopsblc.TaxUtil;
import oopsblc.Trainer;

public class employee_main {

    public static void main(String[] args) {

        Employee emp = new Employee(1551, "Nikhil",
                50000, 5046, 5222);

        Manager mgr = new Manager(101, "Rahul",
                40000, 3000, 2000, 8000);

        Trainer t = new Trainer(201, "Amit",
                35000, 2000, 1500, 3, 1000);

        Sourcing s = new Sourcing(301, "Priya",
                30000, 2000, 1000, 100, 80, 100);

        IO.println("Employee Gross Salary: " + emp.calculateGrossSalary());
        IO.println("Employee Tax: " + TaxUtil.calculateTax(emp));

        IO.println("Manager Gross Salary: " + mgr.calculateGrossSalary());
        IO.println("Manager Tax: " + TaxUtil.calculateTax(mgr));

        IO.println("Trainer Gross Salary: " + t.calculateGrossSalary());
        IO.println("Trainer Tax: " + TaxUtil.calculateTax(t));

        IO.println("Sourcing Gross Salary: " + s.calculateGrossSalary());
        IO.println("Sourcing Tax: " + TaxUtil.calculateTax(s));
    }
}