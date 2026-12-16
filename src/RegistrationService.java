import java.util.*;

public class RegistrationService {
    private final Map<String, Student> students = new LinkedHashMap<>();
    private final Map<String, Course> courses = new LinkedHashMap<>();
    public boolean addStudent(String id, String name) {
        if (id == null || name == null || id.isBlank() || name.isBlank()) return false;
        return students.putIfAbsent(id, new Student(id, name)) == null;
    }
    public boolean addCourse(String id, String title, int capacity) {
        if (id == null || title == null || id.isBlank() || title.isBlank() || capacity <= 0) return false;
        return courses.putIfAbsent(id, new Course(id, title, capacity)) == null;
    }
    public String register(String sid, String cid) {
        Course c = courses.get(cid);
        if (!students.containsKey(sid) || c == null) return "NOT_FOUND";
        if (c.hasStudent(sid)) return "DUPLICATE";
        if (c.isFull()) return "FULL";
        return c.enrollStudent(sid) ? "REGISTERED" : "REJECTED";
    }
    public List<String> schedule(String sid) {
        List<String> result = new ArrayList<>();
        for (Course c : courses.values())
            if (c.hasStudent(sid)) result.add(c.getTitle());
        return result;
    }
    public List<String> getAvailableCourses() {
        List<String> result = new ArrayList<>();
        for (Course c : courses.values())
            if (!c.isFull()) result.add(c.describe());
        return result;
    }
}
