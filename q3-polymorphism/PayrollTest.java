// Nana-Nhyira Ennepa Owusu(22475359)
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] employees = {
                new Employee("Kofi Ntsi","STF-0-834",5000.0),
                new HourlyEmployee("Blessing Owusu","STF-1-786",15.0,180.0),
                new CommissionEmployee("Herbert Tawia","STF-2-837",2000.0,35,20.0),
                new Intern("Conor McGregor","STF-3-284")
        };

        System.out.println("---Staff List---");
        for(Employee e : employees){
            System.out.println(e);
        }

        System.out.println("---Total Payroll---");
        System.out.printf("Total Employee Payroll: GHS %.2f%n",Payroll.totalPayroll(employees));

        Employee sampleEmployee = employees[1];
        System.out.println("Bonus for " + sampleEmployee.getName());
        System.out.printf("Default Bonus: GHS %.2f%n",Payroll.calculateBonus(sampleEmployee));
        System.out.printf("Custom Bonus: GHS %.2f%n", Payroll.calculateBonus(sampleEmployee,30));

        System.out.println("---Staff Descriptions---");
        for(Employee e : employees){
            System.out.println(Payroll.describe(e));
        }
    }
}
