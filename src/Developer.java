public class Developer extends Employee {
    private String mainLanguage;

    public Developer(String employeeId, String firstName, String lastName,
                     double baseSalary, String mainLanguage) {
        super(employeeId, firstName, lastName, baseSalary);
        this.mainLanguage = mainLanguage;
    }

    @Override
    public double calculateMonthlyCost() {
        return getBaseSalary() + 500;
    }

    @Override
    public String introduceYourself() {
        return "Developer using " + mainLanguage;
    }

    public void printTechnologies() {
        System.out.println("Language: " + mainLanguage);
    }
}