import entity.Student;
import entity.Course;
import entity.Enrollment;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        LearnTrackSystem system = new LearnTrackSystem();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n====== LearnTrack Menu ======");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");
            System.out.println("4. Add Course");
            System.out.println("5. View Courses");
            System.out.println("6. Enroll Student");
            System.out.println("7. View Enrollments");
            System.out.println("8. Search Student by ID");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter First Name: ");
                    String firstName = sc.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lastName = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Batch: ");
                    String batch = sc.nextLine();

                    Student student = new Student(id, firstName, lastName, email, batch, true);

                    system.addStudent(student);
                    break;

                case 2:
                    system.viewStudents();
                    break;

                case 3:
                    System.out.println("Exiting LearnTrack...");
                    break;
                case 4:
                    System.out.print("Enter Course ID: ");
                    int courseId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course Name: ");
                    String courseName = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    System.out.print("Enter Duration (weeks): ");
                    int duration = sc.nextInt();
                    sc.nextLine();

                    Course course = new Course(courseId, courseName, description, duration, true);

                    system.addCourse(course);
                    break;

                case 5:
                    system.viewCourses();
                    break;
                case 6:
                    System.out.print("Enter Enrollment ID: ");
                    int enrollmentId = sc.nextInt();

                    System.out.print("Enter Student ID: ");
                    int studentId = sc.nextInt();

                    System.out.print("Enter Course ID: ");
                    int enrolledCourseId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Enrollment Date: ");
                    String enrollmentDate = sc.nextLine();

                    Enrollment enrollment = new Enrollment(
                            enrollmentId,
                            studentId,
                            enrolledCourseId,
                            enrollmentDate,
                            "ACTIVE"
                    );

                    system.enrollStudent(enrollment);
                    break;

                case 7:
                    system.viewEnrollments();
                    break;
                case 8:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = sc.nextInt();

                    system.searchStudentById(searchId);
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 3);

        sc.close();
    }
}