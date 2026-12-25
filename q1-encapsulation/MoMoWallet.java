// Nana-Nhyira Ennepa Owusu(22475359)
// Sub-question 1
public class MoMoWallet{
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    // 2
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits and must start with 0");
        }
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("Pin must be 4 digits long");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
    }

    // 3
    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    // 4
    public boolean withdraw(double amount, String pin) {
        if (pin == null || !this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0 || amount > balance || (withdrawnToday + amount) > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    // 5
    public boolean transfer(MoMoWallet to, double amount, String pin){
        if(to == null || to == this){
            return false;
        }
        if(amount<= 0 || pin == null || !this.pin.equals(pin)){
            return false;
        }
        if((withdrawnToday + amount) > DAILY_LIMIT || amount > balance){
            return false;
        }
        if(!this.withdraw(amount, pin)){
            return false;
        }
        return to.deposit(amount);
    }

    // 6
    public boolean changePin(String oldPin, String newPin){
    if(oldPin == null || newPin == null){
        return false;
    }
    if(!this.pin.equals(oldPin)){
        return false;
    }
    if(!newPin.matches("\\d{4}")){
        return false;
    }
    this.pin = newPin;
    return true;
    }

    // 8
    public String getOwnerName(){
        return ownerName;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public double getBalance(){
        return balance;
    }
    public int getTransactionCount(){
        return transactionCount;
    }
    public String getMaskedPhone(){
        if(phoneNumber == null){
            return null;
        }
        return phoneNumber.substring(0,3) + "****" + phoneNumber.substring(7);
        }

    // 9
        @Override
    public String toString(){
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(),balance);
    }
}



