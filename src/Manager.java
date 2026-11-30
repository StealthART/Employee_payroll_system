// Another Child Class of Employee
public class Manager extends Employee {

    // private essentials of Manager Class
    private double Allowance;
    private double BONUS;

    // constructor for Manager
    public Manager(String name, int id, double base, double allowance, double bonus) {
        super(name, id, base);
        ST_ALLOWANCE(allowance);
        ST_BONUS(bonus);
    }

    // Get methods for Allowance and Bonus
    public double ALLOWANCE() {
        return Allowance;
    }
    public double BONUS() {
        return BONUS;
    }

    // Setter methods for Allowance and Bonus
    public void ST_ALLOWANCE(double allowance) {
        if (allowance < 0)
            throw new IllegalArgumentException("Allowance can't be negative");
        this.Allowance = allowance;
    }
    public void ST_BONUS(double BONUS) {
        if (BONUS < 0)
            throw new IllegalArgumentException("Bonus can't be negative");
        this.BONUS = BONUS;
    }

    @Override
    public double CalculateSL() {
        return Salary() + Allowance + BONUS;
    }
}