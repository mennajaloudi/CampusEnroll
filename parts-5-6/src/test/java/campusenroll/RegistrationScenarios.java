package campusenroll;

final class RegistrationScenarios {
    private RegistrationScenarios() { }

    static RegistrationService fixture() {
        RegistrationService service = new RegistrationService();
        service.addStudent(new Student("S01", "Demo Student"));
        service.addStudent(new Student("S02", "Second Student"));
        service.addCourse(new Course("SE101", "Software Engineering", 1));
        service.addCourse(new Course("CS102", "Programming", 2));
        return service;
    }

    static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Unexpected result.");
        }
    }

    static void rejected(Runnable action, String message) {
        try {
            action.run();
        } catch (IllegalArgumentException ex) {
            check(message.equals(ex.getMessage()));
            return;
        }
        throw new AssertionError("Expected rejection.");
    }

    static void addStudent() {
        RegistrationService service = new RegistrationService();
        service.addStudent(new Student("S01", "Demo Student"));
        check(service.registeredCourses("S01").isEmpty());
    }

    static void addAndListCourse() {
        RegistrationService service = new RegistrationService();
        service.addCourse(new Course("SE101", "Software Engineering", 2));
        check(service.availableCourses().size() == 1);
        check(service.availableCourses().get(0).id().equals("SE101"));
    }

    static void successfulRegistration() {
        RegistrationService service = fixture();
        service.register("S01", "CS102");
        check(service.registeredCourses("S01").get(0).id().equals("CS102"));
        check(service.seatsLeft("CS102") == 1);
    }

    static void duplicateRegistration() {
        RegistrationService service = fixture();
        service.register("S01", "CS102");
        rejected(() -> service.register("S01", "CS102"), "Student already registered.");
        check(service.seatsLeft("CS102") == 1);
    }

    static void unknownStudent() {
        RegistrationService service = fixture();
        rejected(() -> service.register("S99", "CS102"), "Student not found.");
        check(service.seatsLeft("CS102") == 2);
    }

    static void unknownCourse() {
        RegistrationService service = fixture();
        rejected(() -> service.register("S01", "BAD"), "Course not found.");
        check(service.registeredCourses("S01").isEmpty());
    }

    static void fullCourse() {
        RegistrationService service = fixture();
        service.register("S01", "SE101");
        rejected(() -> service.register("S02", "SE101"), "Course is full.");
        check(service.availableCourses().stream().noneMatch(c -> c.id().equals("SE101")));
        check(service.registeredCourses("S02").isEmpty());
    }

    static void duplicateIds() {
        RegistrationService service = fixture();
        rejected(() -> service.addStudent(new Student("S01", "Other")), "Student ID already exists.");
        rejected(() -> service.addCourse(new Course("SE101", "Other", 2)), "Course ID already exists.");
        check(service.seatsLeft("SE101") == 1);
    }

    static void invalidInput() {
        rejected(() -> new Student("", "Demo"), "Student ID and name are required.");
        rejected(() -> new Course("C01", "Demo", 0), "Course ID, title and positive capacity are required.");
    }
}
