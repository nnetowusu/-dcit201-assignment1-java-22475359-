// Nana-Nhyira Ennepa Owusu(22475359)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        Notification Sms1 = new SmsNotification("0241234567","Your OTP code is 482910.");

        String longSmsText = "A".repeat(175);
        Notification longSms = new SmsNotification("0559876543",longSmsText);

        Notification Sms2 = new SmsNotification("233241234567","This SMS should fail validation.");

        Notification Email1 = new EmailNotification("ama@ug.edu.gh","Welcome to the DCIT 201 lab session!");

        Notification Email2 = new EmailNotification("invalid-email","This email should fail validation.");

        Notification Push1 = new PushNotification("tok_9876543210","New assignment feedback is available.");

        Notification Push2 = new PushNotification("tok_123","This push token should fail.");

        service.add(Sms1);
        service.add(longSms);
        service.add(Sms2);
        service.add(Email1);
        service.add(Email2);
        service.add(Push1);
        service.add(Push2);

        System.out.println("---SENDING NOTIFICATIONS---");
        double totalCost = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println(" SCHEDULING VALID SCHEDULABLE NOTIFICATIONS ");
        service.scheduleAll("2026-12-20 09:00");
    }
}


