import java.util.Scanner;

class Student {

    int rollNo;
    String name;
    int totalClasses;
    int attendedClasses;

    Student(int rollNo, String name, int totalClasses, int attendedClasses) {

        this.rollNo = rollNo;
        this.name = name;
        this.totalClasses = totalClasses;
        this.attendedClasses = attendedClasses;
    }

    void calculateAttendance() {

        double percentage = ((double) attendedClasses / totalClasses) * 100;

        System.out.println("\n=== Attendance Record ===");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Student Name: " + name);
        System.out.println("Total Classes: " + totalClasses);
        System.out.println("Attended Classes: " + attendedClasses);
        System.out.println("Attendance Percentage: " + percentage + "%");

        if (percentage >= 75) {
            System.out.println("Status: Eligible");
        } else {
            System.out.println("Status: Not Eligible");
        }
    }
}

public class AttendanceManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Total Classes: ");
        int totalClasses = sc.nextInt();

        System.out.print("Enter Attended Classes: ");
        int attendedClasses = sc.nextInt();

        Student s1 = new Student(rollNo, name, totalClasses, attendedClasses);

        s1.calculateAttendance();

        sc.close();
    }
}