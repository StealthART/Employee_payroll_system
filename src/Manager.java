public class Manager extends Employee {
    private double allowance;
    private double bonus;

    public Manager(String name, int id, double base, double allowance, double bonus) {
        super(name, id, base);
        setAllowance(allowance);
        setBonus(bonus);
    }

    public double getAllowance() {
        return allowance;
    }

    public double getBonus() {
        return bonus;
    }

    public void setAllowance(double allowance) {
        if (allowance < 0)
            throw new IllegalArgumentException("Allowance can't be negative");

        this.allowance = allowance;
    }

    public void setBonus(double bonus) {
        if (bonus < 0)
            throw new IllegalArgumentException("Bonus can't be negative");

        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + allowance + bonus;
    }
}