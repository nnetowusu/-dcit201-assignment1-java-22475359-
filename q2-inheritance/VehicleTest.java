// Nana-Nhyira Ennepa Owusu(22475359)
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles= {
                new Trotro("GT-7823-23",30,15.0,"Accra - Cape Coast"),
                new Taxi("GC-3980-25",20.0,true),
                new IntercityBus("GI-2409-26",50,45,"Intercity STC Coaches Limited"),
                new VipBus("GV-4625-23",40,35.0,"VIP Jeoun Transport",false)
        };

        double distanceKm = 25.0;

        for (Vehicle vehicle : vehicles){
            double fare = vehicle.calculateFare(distanceKm);
            System.out.println(vehicle.getDetails());
            System.out.printf(distanceKm + " km fare: GHS %.2f%n",fare);
        }
    }
}
