class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId,
                          double hourlyRate, double hoursWorked) {

        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        } else {
            double normalPay = 160 * hourlyRate;
            double overtime = (hoursWorked - 160) * hourlyRate * 1.5;

            return normalPay + overtime;
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}