// Name: Princess Archer | ID: 22437810 | Q4
public class NotificationTest {
    public static void main(String[] args) {
        Notification n = new Notification("0241234567", "hi");

        NotificationService service = new NotificationService();
        String longSms = "A".repeat(175); // > 160 chars -> 2 parts (GHS 0.10)
    
        service.add(new SmsNotification("0241234567", "Lab starts at 9am."));
        service.add(new SmsNotification("0241234567", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Quiz results are out."));
        service.add(new PushNotification("tok_123456789", "New announcement."));
        service.add(new EmailNotification("bad-email", "Test")); // Invalid recipient

        double total = service.sendAll();
        System.out.printf("Total Cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-28 08:00");
    }
}