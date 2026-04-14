import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        Employee e1 = new Employee("E-101", "Megan", "Fox", 1400.0);
        Employee e2 = new Employee("E-201", "Ann", "Hataway", 9800.0);

        employees.add(e1);
        employees.add(e2);

        for (Employee e : employees) {
            System.out.println(e);
        }

        double total = 0;
        for (Employee e : employees) {
            total += e.calculateMonthlyCost();
        }

        System.out.println("Total cost: " + total);

        System.out.println(e1.introduceYourself());

        if (e1 instanceof Employee) {
            Employee e = (Employee) e1;
            System.out.println(e.getEmployeeId());
        }

        System.out.println(e1.equals(new Employee("E-101", "X", "Y", 0)));
    }
}