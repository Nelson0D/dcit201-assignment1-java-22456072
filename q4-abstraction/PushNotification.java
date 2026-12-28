//Name: Nelson Owusu Duodu   Student ID: 22456072   Question 4

public class PushNotification extends Notification{

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String token = getRecipient();

        if (token == null || token.length() < 12) {
            return false;
        }
        return token.substring(0, 4).equals("tok_");
    }

    @Override
    public double getCost() {
        return 0;
    }
}