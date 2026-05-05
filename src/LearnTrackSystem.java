import entity.Student;
import entity.Course;
import entity.Enrollment;

import java.util.ArrayList;

public class LearnTrackSystem {

    ArrayList<Student> students = new ArrayList<>();
    ArrayList<Course> courses = new ArrayList<>();
    ArrayList<Enrollment> enrollments = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    // View All Students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student student : students) {
                System.out.println(
                        "ID: " + student.getId() +
                                ", Name: " + student.getFirstName() + " " + student.getLastName() +
                                ", Email: " + student.getEmail() +
                                ", Batch: " + student.getBatch() +
                                ", Active: " + student.isActive()
                );
            }
        }
    }
        public void addCourse(Course course) {
            courses.add(course);
            System.out.println("Course added successfully!");
        }
    public void viewCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            for (Course course : courses) {
                System.out.println(
                        "ID: " + course.getId() +
                                ", Course Name: " + course.getCourseName() +
                                ", Description: " + course.getDescription() +
                                ", Duration: " + course.getDurationInWeeks() + " weeks" +
                                ", Active: " + course.isActive()
                );
            }
        }
    }
        public void enrollStudent(Enrollment enrollment) {
            enrollments.add(enrollment);
            System.out.println("Student enrolled successfully!");
        }
    public void viewEnrollments() {
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
        } else {
            for (Enrollment enrollment : enrollments) {
                System.out.println(
                        "Enrollment ID: " + enrollment.getId() +
                                ", Student ID: " + enrollment.getStudentId() +
                                ", Course ID: " + enrollment.getCourseId() +
                                ", Date: " + enrollment.getEnrollmentDate() +
                                ", Status: " + enrollment.getStatus()
                );
            }
        }
    }
    public void searchStudentById(int id) {
        boolean found = false;

        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println(
                        "ID: " + student.getId() +
                                ", Name: " + student.getFirstName() + " " + student.getLastName() +
                                ", Email: " + student.getEmail() +
                                ", Batch: " + student.getBatch() +
                                ", Active: " + student.isActive()
                );
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }
    }

