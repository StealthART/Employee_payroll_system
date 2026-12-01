public class Employee {
    // private fields (hiding Employees Confidential Data)
    // not accessible to other classes directly
    private String name;
    private int id;
    private double Basic_Salary;

    // constructors
    public Employee(String name, int id, double Basic_Salary) {
        this.name = name;
        this.id = id;

        // checking whether it is negative or not
        ST_Basic_Salary(Basic_Salary);
    }
    // other classes can read values safely
    // get method for name
    public String Name() {
        return name;
    }
    // get method for ID
    public int ID() {
        return id;
    }
    // get method for base salary
    public double Salary() {
        return Basic_Salary;
    }

    // constructor for Base Salary
    public void ST_Basic_Salary(double baseSalary) {
        if (baseSalary < 0)
            // Checking if the salary is negative or not
            throw new IllegalArgumentException("Salary can't be negative");
            // throw tells Java to stop execution right here
        // so if negative this will be skipped
        this.Basic_Salary = baseSalary;
    }

    public double CalculateSL() {
        return Basic_Salary;
    }

    public void display() {
        displayInfo();
    }

    public void displayInfo() {
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+CalculateSL());
    }
}