package oopsblc;

import oopselc.Manager;

public class TaxUtil {

    public static double calculateTax(Employee e) {
        double salary = e.calculateGrossSalary();
        return salary > 50000 ? salary * 0.20 : salary * 0.05;
    }

    public static double calculateTax(Manager m) {
        double salary = m.calculateGrossSalary();
        return salary > 50000 ? salary * 0.20 : salary * 0.05;
    }

    public static double calculateTax(Trainer t) {
        double salary = t.calculateGrossSalary();
        return salary > 50000 ? salary * 0.20 : salary * 0.05;
    }

    public static double calculateTax(Sourcing s) {
        double salary = s.calculateGrossSalary();
        return salary > 50000 ? salary * 0.20 : salary * 0.05;
    }
}
