// Nana-Nhyira Ennepa Owusu(22475359)
// Sub-question 6
public class Payroll {
    // a
    public static double totalPayroll(Employee[] staff){
        if(staff == null){
            return 0.0;
        }
        double total = 0.0;
        for(Employee e : staff){
            if(e != null){
               total += e.calculatePay();
            }
        }
        return total;
    }

    // b
    public static double calculateBonus(Employee e){
        return e.calculatePay() * 0.1;
    }
    public static double calculateBonus(Employee e, double percent){
        return e.calculatePay() * (percent/100);
    }

    // c
    public static String describe(Employee e){
        if(e instanceof HourlyEmployee hourlyEmployee){
            return e.getName() + " is an hourly worker who worked " + hourlyEmployee.getHoursWorked()+ " hours";
        }
        if(e instanceof CommissionEmployee commissionEmployee){
            return e.getName() + " is a commissioned staff member with total sales of " + commissionEmployee.getTotalSales();
        }
        return e.getName() + " is on a fixed pay.";
    }
}
