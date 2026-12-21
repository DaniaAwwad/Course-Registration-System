
package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import models.Administrator;
import models.Course;
import models.Student;
import services.CourseSearchService;
import services.RegistrationService;

public class Main {

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static void displayCourses(List<Course> courses) {
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i));
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        RegistrationService registrationService =
                new RegistrationService();

        CourseSearchService searchService =
                new CourseSearchService();

        Administrator administrator =
                new Administrator("ADM001", "System Administrator");

        List<Student> students = new ArrayList<>();

        // Initial sample student
        Student student = new Student("20231001", "Dania");
        student.addCompletedCourse("CS101");
        students.add(student);

        Student currentStudent = student;

        // Initial course catalog
        List<Course> courses = new ArrayList<>();

        courses.add(new Course(
                "CS201", "Data Structures", 3, 2, "CS101"));

        courses.add(new Course(
                "SE301", "Software Engineering Tools", 3, 30, null));

        courses.add(new Course(
                "SE302", "Advanced Software Design", 3, 25, "SE301"));

        courses.add(new Course(
                "DB201", "Database Systems", 3, 1, null));

        boolean running = true;

        while (running) {

            System.out.println("\n=== Course Registration System ===");
            System.out.println("Current Student: "
                    + currentStudent.getFullName()
                    + " (" + currentStudent.getStudentId() + ")");

            System.out.println("1. View Available Courses");
            System.out.println("2. Register for a Course");
            System.out.println("3. Drop a Course");
            System.out.println("4. View My Schedule");
            System.out.println("5. Add Student");
            System.out.println("6. Select Student");
            System.out.println("7. Add Course");
            System.out.println("8. Search Course");
            System.out.println("9. Exit");

            int choice = readInt(scanner, "Choose an option: ");

            switch (choice) {

                case 1: {
                    System.out.println("\n--- Available Courses ---");

                    List<Course> availableCourses =
                            searchService.getAvailableCourses(courses);

                    displayCourses(availableCourses);
                    break;
                }

                case 2: {
                    System.out.println("\n--- Available Courses ---");

                    List<Course> availableCourses =
                            searchService.getAvailableCourses(courses);

                    displayCourses(availableCourses);

                    if (availableCourses.isEmpty()) {
                        break;
                    }

                    int index = readInt(
                            scanner, "Enter course number to register: ") - 1;

                    if (index >= 0 && index < availableCourses.size()) {
                        registrationService.registerCourse(
                                currentStudent, availableCourses.get(index));
                    } else {
                        System.out.println("Invalid course number.");
                    }
                    break;
                }

                case 3: {
                    System.out.println("\n--- Registered Courses ---");

                    List<Course> registeredCourses =
                            currentStudent.getRegisteredCourses();

                    displayCourses(registeredCourses);

                    if (registeredCourses.isEmpty()) {
                        break;
                    }

                    int index = readInt(
                            scanner, "Enter course number to drop: ") - 1;

                    if (index >= 0 && index < registeredCourses.size()) {
                        registrationService.dropCourse(
                                currentStudent, registeredCourses.get(index));
                    } else {
                        System.out.println("Invalid course number.");
                    }
                    break;
                }

                case 4:
                    registrationService.printStudentSchedule(currentStudent);
                    break;

                case 5: {
                    System.out.println("\n--- Add New Student ---");

                    System.out.print("Enter student ID: ");
                    String studentId = scanner.nextLine().trim();

                    boolean duplicate = false;

                    for (Student existingStudent : students) {
                        if (existingStudent.getStudentId()
                                .equalsIgnoreCase(studentId)) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Error: Student ID already exists.");
                        break;
                    }

                    System.out.print("Enter student full name: ");
                    String fullName = scanner.nextLine().trim();

                    try {
                        Student newStudent =
                                new Student(studentId, fullName);

                        System.out.print(
                                "Enter completed course codes separated by commas "
                                + "(or press Enter if none): ");

                        String completedCourses = scanner.nextLine().trim();

                        if (!completedCourses.isEmpty()) {
                            String[] courseCodes =
                                    completedCourses.split(",");

                            for (String code : courseCodes) {
                                if (!code.trim().isEmpty()) {
                                    newStudent.addCompletedCourse(code.trim());
                                }
                            }
                        }

                        students.add(newStudent);
                        currentStudent = newStudent;

                        System.out.println("Student added successfully.");
                        System.out.println("Current student changed to "
                                + newStudent.getFullName());

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }

                case 6: {
                    System.out.println("\n--- Select Student ---");

                    for (int i = 0; i < students.size(); i++) {
                        Student s = students.get(i);

                        System.out.println((i + 1) + ". "
                                + s.getFullName() + " ("
                                + s.getStudentId() + ")");
                    }

                    int index = readInt(
                            scanner, "Enter student number: ") - 1;

                    if (index >= 0 && index < students.size()) {
                        currentStudent = students.get(index);

                        System.out.println("Current student changed to "
                                + currentStudent.getFullName());
                    } else {
                        System.out.println("Invalid student number.");
                    }
                    break;
                }

                case 7: {
                    System.out.println("\n--- Add New Course ---");

                    System.out.print("Enter course code: ");
                    String courseCode = scanner.nextLine().trim();

                    if (searchService.searchByCourseCode(
                            courses, courseCode) != null) {
                        System.out.println("Error: Course already exists.");
                        break;
                    }

                    System.out.print("Enter course name: ");
                    String courseName = scanner.nextLine().trim();

                    int creditHours = readInt(
                            scanner, "Enter credit hours: ");

                    int maxSeats = readInt(
                            scanner, "Enter maximum seats: ");

                    System.out.print(
                            "Enter prerequisite course code "
                            + "(or press Enter if none): ");

                    String prerequisite = scanner.nextLine().trim();

                    if (prerequisite.isEmpty()) {
                        prerequisite = null;
                    }

                    try {
                        Course newCourse = new Course(
                                courseCode,
                                courseName,
                                creditHours,
                                maxSeats,
                                prerequisite
                        );

                        administrator.addCourse(courses, newCourse);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                }

                case 8: {
                    System.out.println("\n--- Search Course ---");

                    System.out.print("Enter course code: ");
                    String code = scanner.nextLine().trim();

                    Course foundCourse =
                            searchService.searchByCourseCode(courses, code);

                    if (foundCourse != null) {
                        System.out.println("Course found:");
                        System.out.println(foundCourse);
                    } else {
                        System.out.println("Course not found.");
                    }
                    break;
                }

                case 9:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Choose from 1 to 9.");
            }
        }

        scanner.close();
    }
}
