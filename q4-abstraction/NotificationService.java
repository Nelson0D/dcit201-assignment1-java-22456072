//Name: Nelson Owusu Duodu   Student ID: 22456072   Question 4

public class NotificationService {
    private final java.util.List<Notification> notifications = new java.util.ArrayList<>();

    public void add(Notification n) {
        notifications.add(n);
    }

    public double sendAll() {
        double total = 0;

        for (Notification n: notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n: notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}