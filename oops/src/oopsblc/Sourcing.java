package oopsblc;

public class Sourcing {
    int sourceId;
    String sourcaName;
    double basicSalary, HRAPer, DAPer, perkPerEnrollment;
    int enrollmentTarget, enrollmentReached;

    public Sourcing(int id, String name, double salary, double hra,
             double da, int target, int reached, double perk) {
        sourceId = id;
        sourcaName = name;
        basicSalary = salary;
        HRAPer = hra;
        DAPer = da;
        enrollmentTarget = target;
        enrollmentReached = reached;
        perkPerEnrollment = perk;
    }

    public double calculateGrossSalary() {
        double percentage = enrollmentTarget > 0
                ? enrollmentReached * 100.0 / enrollmentTarget
                : 0.0;

        return basicSalary + HRAPer + DAPer
                + (percentage * perkPerEnrollment);
    }
}
