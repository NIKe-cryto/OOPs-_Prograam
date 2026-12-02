package oopsblc;

public class Trainer {
    int trainerId;
    String trainerName;
    double basicSalary, HRAPer, DAPer, perkPerBatch;
    int batchCount;

    public Trainer(int id, String name, double salary, double hra,
            double da, int batches, double perk) {
        trainerId = id;
        trainerName = name;
        basicSalary = salary;
        HRAPer = hra;
        DAPer = da;
        batchCount = batches;
        perkPerBatch = perk;
    }

    public double calculateGrossSalary() {
        return basicSalary + HRAPer + DAPer
                + (batchCount * perkPerBatch);
    }
}
