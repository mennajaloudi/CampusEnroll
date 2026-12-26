package campusenroll;

public final class StandaloneTests {
    private StandaloneTests() { }

    public static void main(String[] args) {
        String[] names = {"addStudent", "addAndListCourse", "successfulRegistration",
                "duplicateRegistration", "unknownStudent", "unknownCourse", "fullCourse",
                "duplicateIds", "invalidInput"};
        Runnable[] tests = {RegistrationScenarios::addStudent, RegistrationScenarios::addAndListCourse,
                RegistrationScenarios::successfulRegistration, RegistrationScenarios::duplicateRegistration,
                RegistrationScenarios::unknownStudent, RegistrationScenarios::unknownCourse,
                RegistrationScenarios::fullCourse, RegistrationScenarios::duplicateIds,
                RegistrationScenarios::invalidInput};
        int failed = 0;
        for (int i = 0; i < tests.length; i++) {
            try {
                tests[i].run();
                System.out.printf("PASS  TC%02d  %s%n", i + 1, names[i]);
            } catch (RuntimeException | AssertionError ex) {
                failed++;
                System.out.printf("FAIL  TC%02d  %s: %s%n", i + 1, names[i], ex.getMessage());
            }
        }
        System.out.printf("Tests: %d | Passed: %d | Failed: %d%n", tests.length,
                tests.length - failed, failed);
        if (failed > 0) {
            System.exit(1);
        }
    }
}
