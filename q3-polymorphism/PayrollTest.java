// Name: Nana Kojo Sika Adu | Student ID: 22443617 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "E001", 4000),
            new HourlyEmployee("Yaw Darko", "E002", 25, 170),
            new CommissionEmployee("Efua Sarpong", "E003", 2000, 30000, 0.05),
            new Intern("Kwame Asare", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}