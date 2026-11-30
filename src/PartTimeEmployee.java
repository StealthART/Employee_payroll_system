public class PartTimeEmployee extends Employee {
    private int hours;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hours, double hourlyRate) {
        super(name, id, 0);
        setHours(hours);
        setHourlyRate(hourlyRate);
    }

    public int getHours() {
        return hours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHours(int hours) {
        if (hours < 0)
            throw new IllegalArgumentException("Hours can't be negative");

        this.hours = hours;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate < 0)
            throw new IllegalArgumentException("Hourly rate can't be negative");

        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hours * hourlyRate;
    }
}