/*WAP to Design Student management System
develop a function that stores username and display Welcome Message with student name,
a function to store course detail like course code and duration
now add provision for student to update or change its course code but we want existing details of course whenever required
 */
import java.util.Scanner;

class SMS {

    public SMS() {
        System.out.println("Welcome to Student Management System !!!");
    }

    public static void main(String[] args) {

        SMS obj = new SMS();   // Constructor call

        StudentDetails s = new StudentDetails();
        CourseDetails c = new CourseDetails();
        Marks m = new Marks();

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Store Student Details");
            System.out.println("2. Display Student Details");
            System.out.println("3. Update Student Name");

            System.out.println("4. Store Course Details");
            System.out.println("5. Display Course Details");
            System.out.println("6. Update Course Code");
            System.out.println("7. Delete Course Code");

            System.out.println("8. Store Marks");
            System.out.println("9. Display Marks");

            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    s.storeStudentDetails();
                    break;

                case 2:
                    s.displayStudentDetails();
                    break;

                case 3:
                    s.updateStudentName();
                    break;

                case 4:
                    c.storeCourseDetails();
                    break;

                case 5:
                    c.displayCourseDetails();
                    break;

                case 6:
                    c.updateCourseCode();
                    break;

                case 7:
                    c.deleteCourseCode();
                    break;

                case 8:
                    m.storeMarks();
                    break;

                case 9:
                    m.displayMarks();
                    break;

                case 10:
                    System.out.println("Exiting... Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try again.");
            }

        } while (choice != 10);
    }
}
class StudentDetails {

    String name;
    String roll;
    String dept;

    Scanner sc = new Scanner(System.in);

    void storeStudentDetails() {
        System.out.println("Enter Your Name:");
        name = sc.nextLine();

        System.out.println("Enter Your Roll No:");
        roll = sc.nextLine();

        System.out.println("Enter Your Department:");
        dept = sc.nextLine();

        System.out.println("Welcome " + name + " !");
    }

    void displayStudentDetails() {
        System.out.println("\n----- Student Information -----");
        System.out.println("Name : " + name);
        System.out.println("Roll No : " + roll);
        System.out.println("Department : " + dept);
    }

    void updateStudentName() {
        System.out.println("Enter New Name:");
        name = sc.nextLine();
        System.out.println("Name Updated Successfully!");
    }
}

class CourseDetails {

    String courseCode;
    int duration;

    Scanner sc = new Scanner(System.in);

    void storeCourseDetails() {

        System.out.println("Enter Course Code:");
        courseCode = sc.nextLine();

        System.out.println("Enter Duration (in mins):");
        duration = sc.nextInt();
        sc.nextLine();

        System.out.println("Course Stored Successfully!");
    }

    void displayCourseDetails() {

        if (courseCode == null) {
            System.out.println("No Course Details Available!");
        } else {
            System.out.println("\n----- Course Information -----");
            System.out.println("Course Code: " + courseCode.toUpperCase());
            System.out.println("Duration: " + duration + " mins");
        }
    }

    void updateCourseCode() {

        if (courseCode == null) {
            System.out.println("No Course Found to Update!");
            return;
        }

        System.out.println("Existing Course Code: " + courseCode);
        System.out.println("Enter New Course Code:");
        courseCode = sc.nextLine();

        System.out.println("Course Code Updated Successfully!");
    }

    void deleteCourseCode() {

        if (courseCode == null) {
            System.out.println("No Course Found to Delete!");
            return;
        }

        courseCode = null;
        duration = 0;

        System.out.println("Course Deleted Successfully!");
    }
}


class Marks {

    Scanner sc = new Scanner(System.in);

    int marks[] = new int[5];
    int total;
    double average;
    char grade;

    void storeMarks() {

        total = 0;

        for (int i = 0; i < 5; i++) {

            System.out.println("Enter Marks of Subject " + (i + 1) + ":");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid Marks! Enter Again.");
                i--;
            } else {
                total += marks[i];
            }
        }

        average = total / 5.0;
        calculateGrade();

        System.out.println("Marks Stored Successfully!");
    }

    void calculateGrade() {

        if (average >= 90)
            grade = 'A';
        else if (average >= 75)
            grade = 'B';
        else if (average >= 60)
            grade = 'C';
        else if (average >= 40)
            grade = 'D';
        else
            grade = 'F';
    }

    void displayMarks() {

        if (total == 0) {
            System.out.println("No Marks Data Available!");
            return;
        }

        System.out.println("\n----- Student Result -----");
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}