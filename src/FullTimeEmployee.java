public class FullTimeEmployee extends Employee {
    private double bonus;
    private double schoolAllowance;
    private double rentalAllowance;
    private double medicalAllowance;

    public FullTimeEmployee(String name, int id, double base, double bonus) {
        super(name, id, base);
        setBonus(bonus);
        setSchoolAllowance(0);
        setRentalAllowance(0);
        setMedicalAllowance(0);
    }

    public FullTimeEmployee(String name, int id, double base, double bonus,
                            double schoolAllowance, double rentalAllowance,
                            double medicalAllowance) {
        super(name, id, base);
        setBonus(bonus);
        setSchoolAllowance(schoolAllowance);
        setRentalAllowance(rentalAllowance);
        setMedicalAllowance(medicalAllowance);
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        if (bonus < 0)
            throw new IllegalArgumentException("Bonus can't be negative");

        this.bonus = bonus;
    }

    public double getSchoolAllowance() {
        return schoolAllowance;
    }

    public void setSchoolAllowance(double schoolAllowance) {
        if (schoolAllowance < 0)
            throw new IllegalArgumentException("School allowance can't be negative");
        this.schoolAllowance = schoolAllowance;
    }

    public double getRentalAllowance() {
        return rentalAllowance;
    }

    public void setRentalAllowance(double rentalAllowance) {
        if (rentalAllowance < 0)
            throw new IllegalArgumentException("Rental allowance can't be negative");
        this.rentalAllowance = rentalAllowance;
    }

    public double getMedicalAllowance() {
        return medicalAllowance;
    }

    public void setMedicalAllowance(double medicalAllowance) {
        if (medicalAllowance < 0)
            throw new IllegalArgumentException("Medical allowance can't be negative");
        this.medicalAllowance = medicalAllowance;
    }

    @Override
    public double CalculateSL() {
        return Salary() + bonus + schoolAllowance + rentalAllowance + medicalAllowance;
    }
}