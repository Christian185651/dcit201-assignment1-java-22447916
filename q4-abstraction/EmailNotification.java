// EmailNotification abstract class GBLI CHRISTIAN TETTEH 22447916
public class EmailNotification extends Notification
        implements Schedulable {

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

        int at = email.indexOf('@');
        int dot = email.indexOf('.', at + 1);

        return at > 0 && dot > at + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime;
    }
}
