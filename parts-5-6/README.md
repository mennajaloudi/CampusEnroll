# CampusEnroll
Java 17+ console application for student course registration. Data is in memory and resets at exit.

## Run locally
- On Linux/macOS with Java 17+: run `sh scripts/test-local.sh`, then `java -cp target/local campusenroll.Main`.
- With a full JDK on Windows PowerShell: `mkdir target\local`, `javac --release 17 -d target/local src/main/java/campusenroll/*.java`, then `java -cp target/local campusenroll.Main`.
- With Maven (network/dependencies available): `mvn clean verify`, then `java -cp target/classes campusenroll.Main`.
- Open pom.xml in IntelliJ IDEA to import the Maven project and run Main.


Run commands from this directory. The earlier project at the repository root uses a separate source layout.

## Verification
The supplied direct JUnit run passed all nine cases. Checkstyle found zero violations in seven Java files. See [JUnit XML](evidence/TEST-campusenroll-actual.xml), [Checkstyle XML](evidence/checkstyle-result.xml) and [console transcript](evidence/demo.txt). The standalone runner checks the same scenarios without JUnit. Maven verification, Jenkins and SonarQube have no confirmed successful run in this package. The configuration assumes this directory as the working directory.

## Live demonstration
Show the [class diagram source](docs/class-diagram.puml) and explain how the service manages capacity. Add S01 and S02, then CS102 with two seats. Register S01 twice and confirm that the duplicate leaves one seat available. Register S02 and check that CS102 disappears from the available list. Display S01's schedule. Run RegistrationServiceTest in IntelliJ with Maven dependencies loaded. Show the shared repository's commits and pull requests for each contributor.
