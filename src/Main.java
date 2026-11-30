import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Employee> staff = new ArrayList<>();

        staff.add(new FullTimeEmployee("Rahim", 1, 30000, 5000));
        staff.add(new Part_time_Employee("Karim", 2, 80, 250));
        staff.add(new Manager("Sumi", 3, 50000, 10000, 8000));

        for (Employee e : staff) {
            e.display();
        }

        // Validation demo
        try {
            new Part_time_Employee("Test", 4, -5, 250);
        } catch (IllegalArgumentException ex) {
            System.out.println("Rejected invalid input: " + ex.getMessage());
        }
    }
}