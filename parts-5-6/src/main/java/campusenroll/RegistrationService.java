package campusenroll;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class RegistrationService {
    private final Map<String, Student> students = new LinkedHashMap<>();
    private final Map<String, Course> courses = new LinkedHashMap<>();
    private final Map<String, Set<String>> registrations = new LinkedHashMap<>();

    public void addStudent(Student student) {
        if (students.putIfAbsent(student.id(), student) != null) {
            throw new IllegalArgumentException("Student ID already exists.");
        }
        registrations.put(student.id(), new LinkedHashSet<>());
    }

    public void addCourse(Course course) {
        if (courses.putIfAbsent(course.id(), course) != null) {
            throw new IllegalArgumentException("Course ID already exists.");
        }
    }

    public List<Course> availableCourses() {
        return courses.values().stream().filter(c -> seatsLeft(c.id()) > 0).toList();
    }

    public int seatsLeft(String courseId) {
        Course course = courses.get(courseId);
        if (course == null) {
            throw new IllegalArgumentException("Course not found.");
        }
        long enrolled = registrations.values().stream().filter(s -> s.contains(courseId)).count();
        return course.capacity() - (int) enrolled;
    }

    public void register(String studentId, String courseId) {
        Set<String> enrolled = registrations.get(studentId);
        if (enrolled == null) {
            throw new IllegalArgumentException("Student not found.");
        }
        if (!courses.containsKey(courseId)) {
            throw new IllegalArgumentException("Course not found.");
        }
        if (enrolled.contains(courseId)) {
            throw new IllegalArgumentException("Student already registered.");
        }
        if (seatsLeft(courseId) == 0) {
            throw new IllegalArgumentException("Course is full.");
        }
        enrolled.add(courseId);
    }

    public List<Course> registeredCourses(String studentId) {
        Set<String> enrolled = registrations.get(studentId);
        if (enrolled == null) {
            throw new IllegalArgumentException("Student not found.");
        }
        List<Course> result = new ArrayList<>();
        for (String id : enrolled) {
            result.add(courses.get(id));
        }
        return List.copyOf(result);
    }
}
