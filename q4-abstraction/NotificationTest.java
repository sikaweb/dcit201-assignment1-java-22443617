// Name: Nana Kojo Sika Adu | Student ID: 22443617 | Question 4

public class NotificationTest {
    public static void main(String[] args) {
        
        NotificationService service = new NotificationService();

        String longMessage = "Reminder: the DCIT 201 lab has moved. ".repeat(5);

        service.add(new SmsNotification("0241234567", "Lectures start Monday."));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your registration is approved."));
        service.add(new PushNotification("tok_abc123456", "New grades are available."));
        service.add(new SmsNotification("12345", "This one should fail."));
        service.add(new EmailNotification("student.name@invalid", "This one should fail."));
        service.add(new PushNotification("tok_1", "This one should fail."));
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("--- Scheduling ---");
        service.scheduleAll("2027-01-15 09:00");
    }
}