//Name: Nelson Owusu Duodu   Student ID: 22456072   Question 4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "";
        for (int i = 0; i < 9; i++) {
            longMessage += "This is a long message.";
        }

        service.add(new SmsNotification("0201234567", "Hello World"));
        service.add(new SmsNotification("0542468024", longMessage));
        service.add(new SmsNotification("123456", "Hello"));
        service.add(new EmailNotification("kofi@email.com", "Sending an email this time."));
        service.add(new EmailNotification("tok_123", "New message"));

        double total = service.sendAll();
        System.out.print("Total cost: GHS " + String.format("%.2f",total) + " ");

        service.scheduleAll("2026-10-12 12:00");
    }

}