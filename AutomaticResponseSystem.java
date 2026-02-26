import java.util.Scanner;

public class AutomaticResponseSystem {

    void startSystem() {

        Scanner sc = new Scanner(System.in);

        int choice;

        System.out.println("===== Welcome to Automatic Response System =====");

        System.out.println("1. Course Suggestion by Stream");
        System.out.println("2. Course Suggestion by Budget");
        System.out.println("3. Course Suggestion by Duration");
        System.out.println("4. Course Suggestion by Mode");
        System.out.println("5. Exit");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            String stream;
            System.out.print("Enter Stream (Humanities / Medical / Non Medical / Commerce): ");
            stream = sc.nextLine();

            if (stream.equalsIgnoreCase("Humanities")) {
                System.out.println("Suggested Courses: BA, BJMC, BFA");
            }
            else if (stream.equalsIgnoreCase("Medical")) {
                System.out.println("Suggested Courses: MBBS, BDS, B.Sc Nursing");
            }
            else if (stream.equalsIgnoreCase("Non Medical")) {
                System.out.println("Suggested Courses: B.Tech, BCA, B.Sc IT");
            }
            else if (stream.equalsIgnoreCase("Commerce")) {
                System.out.println("Suggested Courses: B.Com, BBA, CA");
            }
            else {
                System.out.println("Invalid Stream Entered!");
            }

        }
        else if (choice == 2) {

            double budget;
            System.out.print("Enter Your Maximum Budget: ");
            budget = sc.nextDouble();

            if (budget >= 500000) {
                System.out.println("You can choose: MBBS, B.Tech, BBA");
            }
            else if (budget >= 100000) {
                System.out.println("You can choose: B.Tech, B.Sc Nursing, BBA");
            }
            else if (budget >= 50000) {
                System.out.println("You can choose: BA, B.Com, BCA");
            }
            else {
                System.out.println("Budget too low for available courses.");
            }

        }
        else if (choice == 3) {

            int duration;
            System.out.print("Enter Preferred Duration (in years): ");
            duration = sc.nextInt();

            if (duration == 3) {
                System.out.println("Available 3-year Courses: BA, B.Com, BBA, BCA");
            }
            else if (duration == 4) {
                System.out.println("Available 4-year Courses: B.Tech, B.Sc Nursing");
            }
            else if (duration == 5) {
                System.out.println("Available 5-year Courses: MBBS");
            }
            else {
                System.out.println("No courses available for this duration.");
            }

        }
        else if (choice == 4) {

            String mode;
            System.out.print("Enter Mode (Online / Offline / Hybrid): ");
            mode = sc.nextLine();

            if (mode.equalsIgnoreCase("Online")) {
                System.out.println("Online Courses: B.Com, BCA, BBA");
            }
            else if (mode.equalsIgnoreCase("Offline")) {
                System.out.println("Offline Courses: MBBS, B.Sc Nursing, BA");
            }
            else if (mode.equalsIgnoreCase("Hybrid")) {
                System.out.println("Hybrid Courses: B.Tech, BBA");
            }
            else {
                System.out.println("Invalid Mode Entered!");
            }

        }
        else if (choice == 5) {
            System.out.println("Thank you for using Automatic Response System!");
            System.exit(0);
        }
        else {
            System.out.println("Invalid Choice!");
        }

    }

    public static void main(String[] args) {
        AutomaticResponseSystem obj = new AutomaticResponseSystem();
        obj.startSystem();
    }
}