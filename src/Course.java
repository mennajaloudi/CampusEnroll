import java.util.LinkedHashSet;
import java.util.Set;

public class Course {
    private final String id, title;
    private final int capacity;
    private final Set<String> students = new LinkedHashSet<>();
    public Course(String id, String title, int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        this.id = id; this.title = title; this.capacity = capacity;
    }
    public String getId() { return id; }
    public int getCapacity() { return capacity; }
    public Set<String> getStudents() { return Set.copyOf(students); }
    public String getTitle() { return title; }
    public boolean hasStudent(String id) { return students.contains(id); }
    public boolean isFull() { return students.size() >= capacity; }
    public boolean enrollStudent(String id) {
        return id != null && !id.isBlank() && !isFull() && students.add(id);
    }
    public String describe() {
        return id + " - " + title + " (" + (capacity-students.size()) + " seats left)";
    }
}
