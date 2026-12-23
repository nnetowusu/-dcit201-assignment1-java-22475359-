// 1
public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient,String message){
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient(){
        return recipient;
    }
    public String getMessage(){
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();
    // 2
    public final String send(){
        if(!isValidRecipient()){
            return "FAILED [" + getChannel() +"]: Invalid Recipient '"+recipient+ "'";
        }
        String preview = formatMessagePreview(message,30);
        return String.format("[%s] To: %s | %s | Cost: %.2f",getChannel(),recipient,preview,getCost());
    }

    private String formatMessagePreview(String text,int maxLength){
        if(text == null){
            return "";
        }
        if(text.length() <= maxLength){
            return text;
        }
        return text.substring(0,maxLength) + "...";
    }

}
