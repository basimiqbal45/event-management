public class EventManagement {
    public static void main(String[] args) {
        System.out.println("=== Event Management System ===");
        String[] events = {"Tech Talk", "Hackathon", "Career Fair"};
        for (int i = 0; i < events.length; i++) {
            System.out.println((i + 1) + ". " + events[i]);
        }
        System.out.println("Total events: " + events.length);
        System.out.println("Built and run by Jenkins CI/CD pipeline");
    }
}
