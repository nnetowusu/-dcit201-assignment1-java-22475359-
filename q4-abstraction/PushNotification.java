// Nana-Nhyira Ennepa Owusu(22475359)
// Sub-question 6
public class PushNotification extends Notification{
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "PUSH";
    }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();
        return token != null && token.startsWith("tok_") && token.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
