// Child Class of Employee. it's Part-Time Employee
// so now we can access name, id, getName(), getId(), getBaseSalary(), setBaseSalary(), ar display() here
public class Part_time_Employee extends Employee {

    // child class has its own Data
    private int hours;
    private double Per_Hour_Rate;

    // Constructor in Child Class(runs when object created for Part time Employees)
    public Part_time_Employee(String name, int id, int hours, double hourlyRate) {
        // Calling Parent Class by super()
        super(name, id, 0); // Basic Salary is 0 because Part time employee doesn't have fixed salary
        ST_Hour(hours);
        ST_Per_hour_Rate(hourlyRate);
    }

    // getter methods
    public int Hours_Getter() {
        return hours;
    }
    public double Per_Hour_Rate_Getter() {
        return Per_Hour_Rate;
    }

    // setter methods
    public void ST_Hour(int hours) {
        if (hours < 0)
            throw new IllegalArgumentException("Hours can't be negative");

        this.hours = hours;
    }
    public void ST_Per_hour_Rate(double per_Hour_Rate) {
        if (per_Hour_Rate < 0)
            throw new IllegalArgumentException("Per Hour Rate can't be negative");

        this.Per_Hour_Rate = per_Hour_Rate;
    }

    // Overriding Because same method in the parent class named Employee
    @Override
    public double CalculateSL() {
        return hours * Per_Hour_Rate;
    }
}