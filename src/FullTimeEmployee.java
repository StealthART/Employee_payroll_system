public class FullTimeEmployee extends Employee {
    private double bonus;

    public FullTimeEmployee(String name, int id, double base, double bonus) {
        super(name, id, base);
        setBonus(bonus);
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        if (bonus < 0)
            throw new IllegalArgumentException("Bonus can't be negative");

        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}