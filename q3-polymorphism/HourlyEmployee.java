// Nana-Nhyira Ennepa Owusu(22475359)
// Sub-question 3
public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name,String staffId, double hourlyRate, double hoursWorked){
        super(name,staffId,0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    public double getHoursWorked(){
        return hoursWorked;
    }
    public double getHourlyRate(){
        return hourlyRate;
    }

    @Override
    public double calculatePay(){
        if(hoursWorked <= 160){
            return hourlyRate * hoursWorked;
        }
        double regularPay = 160.0 * hourlyRate;
        double overtimeHours = hoursWorked - 160.0;
        double overtimePay = overtimeHours * (hourlyRate * 1.5);
        return regularPay + overtimePay;
    }
    @Override
    public String getRole(){
        return "Hourly";
    }
}
