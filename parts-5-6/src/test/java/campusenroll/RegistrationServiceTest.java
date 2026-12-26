package campusenroll;

import org.junit.jupiter.api.Test;

class RegistrationServiceTest {
    @Test void addStudent() { RegistrationScenarios.addStudent(); }
    @Test void addAndListCourse() { RegistrationScenarios.addAndListCourse(); }
    @Test void successfulRegistration() { RegistrationScenarios.successfulRegistration(); }
    @Test void duplicateRegistration() { RegistrationScenarios.duplicateRegistration(); }
    @Test void unknownStudent() { RegistrationScenarios.unknownStudent(); }
    @Test void unknownCourse() { RegistrationScenarios.unknownCourse(); }
    @Test void fullCourse() { RegistrationScenarios.fullCourse(); }
    @Test void duplicateIds() { RegistrationScenarios.duplicateIds(); }
    @Test void invalidInput() { RegistrationScenarios.invalidInput(); }
}
