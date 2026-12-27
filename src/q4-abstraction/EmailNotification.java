// Name: Princess Archer | ID: 22437810 | Q4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override public String getChannel() { return "EMAIL"; }

    @Override public boolean isValidRecipient() {
        String r = getRecipient();
        int at = r == null ? -1 : r.indexOf('@');
        return at > 0 && r.indexOf('.', at) > at + 1;
    }

    @Override public double getCost() { return 0.0; }

    @Override public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime + " to " + getRecipient();
    }
}