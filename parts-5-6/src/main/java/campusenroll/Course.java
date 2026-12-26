package campusenroll;

public record Course(String id, String title, int capacity) {
    public Course {
        if (id == null || id.isBlank() || title == null || title.isBlank() || capacity < 1) {
            throw new IllegalArgumentException("Course ID, title and positive capacity are required.");
        }
    }
}
