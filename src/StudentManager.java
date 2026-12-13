import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();
    private final String fileName;

    public StudentManager(String fileName) {
        this.fileName = fileName;
        loadFromFile();
    }

    public boolean addStudent(Student student) {
        if (findById(student.getId()) != null) {
            return false;
        }
        students.add(student);
        saveToFile();
        return true;
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public boolean updateStudent(int id, String name, String course, String email) {
        Student student = findById(id);
        if (student == null) {
            return false;
        }
        student.updateDetails(name, course, email);
        saveToFile();
        return true;
    }

    public boolean deleteStudent(int id) {
        Student student = findById(id);
        if (student == null) {
            return false;
        }
        students.remove(student);
        saveToFile();
        return true;
    }

    private void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    try {
                        students.add(Student.fromCsv(line));
                    } catch (RuntimeException ex) {
                        System.err.println("Skipping invalid record: " + line);
                    }
                }
            }
        } catch (IOException ex) {
            System.err.println("Could not load saved records: " + ex.getMessage());
        }
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Student student : students) {
                writer.write(student.toCsv());
                writer.newLine();
            }
        } catch (IOException ex) {
            System.err.println("Could not save records: " + ex.getMessage());
        }
    }
}
