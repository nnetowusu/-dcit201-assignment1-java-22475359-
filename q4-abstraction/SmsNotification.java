// Nana-Nhyira Ennepa Owusu(22475359)
// Sub-question 4
public class SmsNotification extends Notification implements Schedulable{
    private static final double SMS_COST = 0.05;
    private static final int SEGMENT_LENGTH = 160;
    private String scheduledTime;

    public SmsNotification(String recipient,String message){
        super(recipient,message);
    }

    @Override
    public String getChannel(){
        return "SMS";
    }

    @Override
    public boolean isValidRecipient(){
        String recipient = getRecipient();
        return recipient != null && recipient.matches("0\\d{9}");
    }

    @Override
    public double getCost(){
        String message = getMessage();
        if(message == null || message.isEmpty()){
            return 0.0;
        }
        int segments = (message.length() + SEGMENT_LENGTH -1 )/SEGMENT_LENGTH;
        return segments * SMS_COST;
    }

    @Override
    public String schedule(String dateTime){
        this.scheduledTime = dateTime;
        return "SMS scheduled for " + getRecipient() + " at " + dateTime;
    }

    public String getScheduledTime(){
        return scheduledTime;
    }
}
