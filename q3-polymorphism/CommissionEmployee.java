// Nana-Nhyira Ennepa Owusu(22475359).
// Sub-question 4
public class CommissionEmployee extends Employee{
    private double baseSalary;
    private int totalSales;
    private double commissionRate;

    public CommissionEmployee(String name,String staffId,double baseSalary,int totalSales,double commissionRate){
        super(name,staffId,baseSalary);
        this.baseSalary = baseSalary;
        this.commissionRate = commissionRate;
        this.totalSales = totalSales;
    }
    public double getBaseSalary(){
        return baseSalary;
    }
    public int getTotalSales(){
        return totalSales;
    }
    public double getCommissionRate(){
        return commissionRate;
    }

    @Override
    public double calculatePay(){
        return super.calculatePay() + (totalSales * commissionRate);
    }
    @Override
    public String getRole(){
        return "Commission";
    }
}
