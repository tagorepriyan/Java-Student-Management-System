public class Student {
    private final int id;
    private String name;
    private String course;
    private String email;

    public Student(int id, String name, String course, String email) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public String getEmail() {
        return email;
    }

    public void updateDetails(String name, String course, String email) {
        this.name = name;
        this.course = course;
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("ID: %-6d Name: %-20s Course: %-15s Email: %s",
                id, name, course, email);
    }

    public String toCsv() {
        return id + "," + escape(name) + "," + escape(course) + "," + escape(email);
    }

    private String escape(String value) {
        return value.replace("\\", "\\\\").replace(",", "\\,");
    }

    public static Student fromCsv(String line) {
        String[] parts = line.split("(?<!\\\\),", 4);
        if (parts.length != 4) {
            throw new IllegalArgumentException("Invalid student record");
        }
        return new Student(Integer.parseInt(parts[0]),
                unescape(parts[1]), unescape(parts[2]), unescape(parts[3]));
    }

    private static String unescape(String value) {
        return value.replace("\\,", ",").replace("\\\\", "\\");
    }
}
