# CampusEnroll — Student Course Registration System

A Java console prototype for managing students, courses, seat capacities, and course registration (`Software Engineering Tools and Methods — Project Phase 02`).

## Team Members
| Name | Student ID | Role |
|---|---|---|
| Balqees Fawaeer | 32301002133 | Course Model & Capacity Validation |
| MENNA JALOUDI | 32301002518 | Console Application & Build Setup |
| Esraa ALJABER | 32401002072 | Registration Service & Git Coordination |
| AMJAD ARABIAT | 32301002528 | Student Entity & Documentation |

## Features
- Add students with unique, non-blank IDs and names (`FR-01`)
- Add courses with unique IDs, titles, and positive capacities (`FR-02`)
- Display available courses and remaining seats (`FR-03`)
- Register students while rejecting duplicates, full courses, and missing IDs (`FR-04`)
- Display a student's registered course schedule (`FR-05`)

## Project Structure
```text
├── src/
│   ├── Student.java
│   ├── Course.java
│   ├── RegistrationService.java
│   └── Main.java
├── docs/
│   └── UML_Class_Diagram.png
├── Run_Windows.bat
└── README.md
```

## Compile and Run (Java 17+)
```bash
javac -d out src/*.java
java -cp out Main
```

On Windows, you can also double-click `Run_Windows.bat`.
