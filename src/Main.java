public class Main {
    public static void main(String[] args) {

        ProjectTeam team = new ProjectTeam("Campus App");

        Employee e1 = new Developer("E-101", "Megan", "Fox", 1400.0, "Java");
        Employee e2 = new Tester("E-201", "Ann", "Hataway", 9800.0, true);
        Employee e3 = new Developer("E-102", "John", "Smith", 5000.0, "Kotlin");

        team.addEmployee(e1);
        team.addEmployee(e2);
        team.addEmployee(e3);

        team.printTeamMembers();

        System.out.println("Total cost: " + team.calculateTotalCost());

        System.out.println(e1.introduceYourself());
        System.out.println(e2.introduceYourself());

        if (e1 instanceof Developer) {
            Developer dev = (Developer) e1;
            dev.printTechnologies();
        }

        System.out.println(e1.equals(new Employee("E-101", "X", "Y", 0)));

        System.out.println("ID: " + e1.getEmployeeId());
    }
}