package campusenroll;

import java.util.List;
import java.util.Scanner;

public final class Main {
    private Main() { }

    public static void main(String[] args) {
        RegistrationService service = new RegistrationService();
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("CAMPUSENROLL | Student Course Registration");
            while (true) {
                System.out.println("\n1 Add student | 2 Add course | 3 Available courses");
                System.out.println("4 Register student | 5 Student's courses | 0 Exit");
                System.out.print("Choice: ");
                if (!scanner.hasNextLine()) {
                    return;
                }
                String choice = scanner.nextLine().trim();
                if (choice.equals("0")) {
                    System.out.println("Goodbye.");
                    return;
                }
                try {
                    switch (choice) {
                        case "1" -> {
                            String id = read(scanner, "Student ID: ");
                            String name = read(scanner, "Student name: ");
                            service.addStudent(new Student(id, name));
                            System.out.println("Student added.");
                        }
                        case "2" -> {
                            String id = read(scanner, "Course ID: ");
                            String title = read(scanner, "Course title: ");
                            int capacity = Integer.parseInt(read(scanner, "Capacity: "));
                            service.addCourse(new Course(id, title, capacity));
                            System.out.println("Course added.");
                        }
                        case "3" -> show(service, service.availableCourses());
                        case "4" -> {
                            String id = read(scanner, "Student ID: ");
                            String courseId = read(scanner, "Course ID: ");
                            service.register(id, courseId);
                            System.out.println("Registration successful.");
                        }
                        case "5" -> show(service, service.registeredCourses(read(scanner, "Student ID: ")));
                        default -> System.out.println("Invalid choice.");
                    }
                } catch (IllegalArgumentException ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            }
        }
    }

    private static String read(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static void show(RegistrationService service, List<Course> courses) {
        if (courses.isEmpty()) {
            System.out.println("No courses to display.");
        }
        for (Course course : courses) {
            System.out.printf("%s | %s | seats left: %d%n",
                    course.id(), course.title(), service.seatsLeft(course.id()));
        }
    }
}
