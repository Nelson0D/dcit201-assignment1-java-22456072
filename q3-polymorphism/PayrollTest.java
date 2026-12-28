//name: Nelson Owusu Duodu   Student ID: 22456072   Question 3

class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Kofi ", "EM01", 3000),
                new HourlyEmployee("Kwame ", "EM02", 15, 200),
                new CommissionEmployee("Kojo ", "EM03", 2000, 35, 15),
                new Intern("Ameyaw ", "EM04")
        };

        for (Employee e: staff) {
            System.out.println(e);
        }

        System.out.print("Total payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.print(" Default bonus: GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println(" Other bonus: GHS " + Payroll.calculateBonus(staff[0], 20));

        for(Employee e: staff) {
            System.out.println(Payroll.describe(e));
        }
    }


}