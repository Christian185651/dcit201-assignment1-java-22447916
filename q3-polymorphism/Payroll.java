class Payroll {

    // Calculate total payroll
    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee e : staff) {
            total += e.calculatePay();
        }

        return total;
    }

    // First overloaded method
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Second overloaded method
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    // Describe employee
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " +
                   h.getHoursWorked() + " hours.";
        }

        else if (e instanceof CommissionEmployee c) {
            return e.getName() + " sold GHS " +
                   c.getSalesTotal();
        }

        else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}