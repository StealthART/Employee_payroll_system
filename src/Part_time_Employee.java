// Child Class of Employee. it's Part-Time Employee
// so now we can access name, id, getName(), getId(), getBaseSalary(), setBaseSalary(), ar display() here
public class Part_time_Employee extends Employee {

    // child class has its own Data
    private int hours;
    private double Per_Hour_Rate;
    private int overtimeHours;
    private double overtimeRate;

    // Constructor in Child Class(runs when object created for Part time Employees)
    public Part_time_Employee(String name, int id, int hours, double hourlyRate) {
        // Calling Parent Class by super()
        super(name, id, 0); // Basic Salary is 0 because Part time employee doesn't have fixed salary
        ST_Hour(hours);
        ST_Per_hour_Rate(hourlyRate);
        ST_Overtime_Hour(0);
        ST_Overtime_Rate(0);
    }

    public Part_time_Employee(String name, int id, int hours, double hourlyRate,
                              int overtimeHours, double overtimeRate) {
        super(name, id, 0);
        ST_Hour(hours);
        ST_Per_hour_Rate(hourlyRate);
        ST_Overtime_Hour(overtimeHours);
        ST_Overtime_Rate(overtimeRate);
    }

    // getter methods
    public int Hours_Getter() {
        return hours;
    }
    public double Per_Hour_Rate_Getter() {
        return Per_Hour_Rate;
    }
    public int Overtime_Hours_Getter() {
        return overtimeHours;
    }
    public double Overtime_Rate_Getter() {
        return overtimeRate;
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
    public void ST_Overtime_Hour(int overtimeHours) {
        if (overtimeHours < 0)
            throw new IllegalArgumentException("Overtime hours can't be negative");
        this.overtimeHours = overtimeHours;
    }
    public void ST_Overtime_Rate(double overtimeRate) {
        if (overtimeRate < 0)
            throw new IllegalArgumentException("Overtime rate can't be negative");
        this.overtimeRate = overtimeRate;
    }

    // Overriding Because same method in the parent class named Employee
    @Override
    public double CalculateSL() {
        return (hours * Per_Hour_Rate) + (overtimeHours * overtimeRate);
    }
}