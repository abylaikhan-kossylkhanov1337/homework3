public class NotificationApp {
    public static void main(String[] args) {

        NotificationSender emailSender = new EmailSender();
        NotificationSender smsSender = new SmsSender();

        NotificationService service1 = new NotificationService(emailSender);
        service1.sendNotification("Hello by Email");

        NotificationService service2 = new NotificationService(smsSender);
        service2.sendNotification("Hello by SMS");
    }
}


interface NotificationSender {
    void send(String message);
}


class EmailSender implements NotificationSender {

    @Override
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}


class SmsSender implements NotificationSender {

    @Override
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}


class NotificationService {

    private NotificationSender sender;

    public NotificationService(NotificationSender sender) {
        this.sender = sender;
    }

    public void sendNotification(String message) {
        sender.send(message);
    }
}
