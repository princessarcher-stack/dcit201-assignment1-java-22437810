// Name: Princess Archer | ID: 22437810 | Q4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override public String getChannel() { return "SMS"; }

    @Override public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override public double getCost() {
        // GHS 0.05 per 160-character chunk (rounded up)
        int parts = (int) Math.ceil(getMessage().length() / 160.0);
        return Math.max(1, parts) * 0.05;
    }

    @Override public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime + " to " + getRecipient();
    }
}