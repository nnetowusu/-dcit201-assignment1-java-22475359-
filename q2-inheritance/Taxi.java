// Nana-Nhyira Ennepa Owusu(22475359)
// Sub-question 4
public class Taxi extends Vehicle{
    private boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned){
        super(reg,4,baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned(){
        return airConditioned;
    }
    @Override
    public double calculateFare(double km){
        double taxiFare = super.calculateFare(km);
        if(airConditioned == true){
            return taxiFare * 1.2;
        }
        return taxiFare;
    }
    @Override
    public String getDetails(){
        String acStatus = airConditioned ? "With A/C" : "No A/C";
        return super.getDetails() + " | " + acStatus;
    }
}
