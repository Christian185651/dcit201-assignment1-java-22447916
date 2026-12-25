public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama", "S001", 3000),

            new HourlyEmployee("Kofi", "H001", 20, 180),

            new CommissionEmployee("Akosua", "C001",
                                   2000, 10000, 0.05),

            new Intern("Yaw", "I001")
        };

        System.out.println("===== STAFF PAYROLL =====");

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println();

        System.out.println("Total Payroll: GHS " +
                           Payroll.totalPayroll(staff));

        System.out.println();

        System.out.println("===== BONUS =====");

        System.out.println("10% Bonus: GHS " +
                           Payroll.calculateBonus(staff[0]));

        System.out.println("20% Bonus: GHS " +
                           Payroll.calculateBonus(staff[0], 20));

        System.out.println();

        System.out.println("===== EMPLOYEE DESCRIPTION =====");

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}