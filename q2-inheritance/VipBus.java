// Nana-Nhyira Ennepa Owusu(22475359)
// Sub-question 6
public class VipBus extends IntercityBus{
    boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double
            baseFare, String company, boolean hasWifi){
        super(registrationNumber,capacity,baseFare,company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km){
        double VipBusFare = super.calculateFare(km);
        if(hasWifi == true){
            return VipBusFare * 1.5;
        }
        return VipBusFare;
    }
    @Override
    public String getDetails(){
        String WifiStatus = hasWifi ? "Has Wifi" : "Does not have Wifi";
        return super.getDetails() + " | " + WifiStatus;
    }
}
