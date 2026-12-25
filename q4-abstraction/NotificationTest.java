
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Exams begin soon. ".repeat(10);

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday."));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("student@example.com", "Your results have been published on the portal."));
        service.add(new PushNotification("tok_abc12345", "New assignment posted."));
        service.add(new SmsNotification("12345", "This number is invalid."));

        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        service.scheduleAll("2027-01-10 08:00");
    }
}