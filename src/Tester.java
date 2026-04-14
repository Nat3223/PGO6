public class Tester extends Employee {
    private boolean automationTester;

    public Tester(String employeeId, String firstName, String lastName,
                  double baseSalary, boolean automationTester) {
        super(employeeId, firstName, lastName, baseSalary);
        this.automationTester = automationTester;
    }

    @Override
    public double calculateMonthlyCost() {
        return getBaseSalary() + (automationTester ? 300 : 100);
    }

    @Override
    public String introduceYourself() {
        return "Tester automation: " + automationTester;
    }
}