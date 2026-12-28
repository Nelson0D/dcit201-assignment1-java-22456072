//Name: Nelson Owusu Duodu   Student ID: 22456072   Question 4

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();

        if (email == null) {
            return false;
        }
        boolean hasAt = false;
        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) == '@') {
                hasAt = true;
            } else if (email.charAt(i) == '.' && hasAt) {
                return true;
            }
        }
        return false;

    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email sent to " + getRecipient() + " scheduled for " + dateTime;
    }
}