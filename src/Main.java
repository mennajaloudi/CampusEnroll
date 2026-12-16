public class Main {
    public static void main(String[] args) {
        RegistrationService s = new RegistrationService();
        System.out.println("Add S1: " + s.addStudent("S1", "Student One"));
        System.out.println("Add S2: " + s.addStudent("S2", "Student Two"));
        System.out.println("Add C1: " + s.addCourse("C1", "Software Tools", 1));
        System.out.println("Add C2: " + s.addCourse("C2", "Java", 2));
        System.out.println("Available before: " + s.getAvailableCourses());
        System.out.println("Register S1: " + s.register("S1", "C1"));
        System.out.println("Repeat S1: " + s.register("S1", "C1"));
        System.out.println("Register S2: " + s.register("S2", "C1"));
        System.out.println("Unknown: " + s.register("S9", "C1"));
        System.out.println("Schedule S1: " + s.schedule("S1"));
        System.out.println("Available after: " + s.getAvailableCourses());
        System.out.println("Null student ID: " + s.addStudent(null, "Name"));
        System.out.println("Null course ID: " + s.addCourse(null, "Title", 1));
        System.out.println("Null name: " + s.addStudent("S3", null));
        System.out.println("Null title: " + s.addCourse("C3", null, 1));
    }
}
