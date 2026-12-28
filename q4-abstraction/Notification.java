//Name: Nelson Owusu Duodu   Student ID: 22456072   Question 4

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient(){
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Failed: invalid recipient";
        }
        String shortened = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return "Channel: " + getChannel() + " Recipient: " + recipient + " Message: " + shortened + " Cost: " + getCost();
    }
}