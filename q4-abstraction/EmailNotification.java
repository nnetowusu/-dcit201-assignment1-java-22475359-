// Nana-Nhyira Ennepa Owusu(22475359)
// Sub-question 5
public class EmailNotification extends Notification implements Schedulable{
    private String scheduledTime;

    public EmailNotification(String recipient, String message){
        super(recipient,message);
    }

    @Override
    public String getChannel(){
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient(){
        String recipient = getRecipient();
        if(recipient == null){
            return false;
        }
        int atIndex = recipient.indexOf('@');
        if(atIndex <= 0){
            return false;
        }
        int dotIndex = recipient.indexOf('.',atIndex + 1);
        return dotIndex > atIndex + 1 && dotIndex < recipient.length() -1;
    }

    @Override
    public double getCost(){
      return 0.0;
    }

    @Override
    public String schedule(String dateTime){
        this.scheduledTime = dateTime;
        return "Email scheduled for " + getRecipient() + " at " + dateTime;
    }
    public String getScheduledTime(){
        return scheduledTime;
    }
}
