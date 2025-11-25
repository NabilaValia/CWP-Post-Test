public class Accounting extends Employee implements Payable {

    private static final String SPECIAL_ID = "A001";
    private double baseSalaryStaff = 5000.0;
    private double baseSalaryManager = 7000.0;

    public Accounting(String id, String name, String gender, int age) {
        super(id, name, gender, age, "Accounting");
    }

    @Override
    public String getEmployeeInfo() {
        if (getId().equals(SPECIAL_ID)) {
            return getInfo() + " | Role: Accounting | Only special Accounting can calculate salaries for Staff & Manager | Special Accounting";
        } else {
            return getInfo() + " | Role: Accounting | Only special Accounting can calculate salaries for Staff & Manager | Tried by non-special Accounting";
        }
    }

    private double coreSalary(Employee e) {
        if (e.getRole().equalsIgnoreCase("Staff")) {
            return baseSalaryStaff;
        } else if (e.getRole().equalsIgnoreCase("Manager")) {
            return baseSalaryManager;
        }
        return 0.0;
    }

    @Override
    public double calculateSalary(Employee e) {
        if (!getId().equals(SPECIAL_ID)) {
            System.out.println("You do not have access to calculate salary!");
            return 0.0;
        }
        return coreSalary(e);
    }

    @Override
    public double calculateSalary(Employee e, double bonusFactor) {
        if (!getId().equals(SPECIAL_ID)) {
            System.out.println("You do not have access to calculate salary!");
            return 0.0;
        }
        double base = coreSalary(e);
        return base + (base * bonusFactor);
    }
}
