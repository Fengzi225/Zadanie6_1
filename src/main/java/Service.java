import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Service {

    private final String dbFile = "db.txt";

    public boolean addStudent(Student student) throws IOException {
        if (findStudentByAlbumNumber(student.getAlbumNumber()) != null) {
            return false;
        }
        try (BufferedWriter b = new BufferedWriter(new FileWriter(dbFile, true))) {
            b.append(student.ToString());
            b.newLine();
        }
        return true;
    }

    public Collection<Student> getStudents() throws IOException {
        var ret = new ArrayList<Student>();
        File file = new File(dbFile);
        if (!file.exists()) {
            return ret;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    ret.add(Student.Parse(line));
                }
            }
        }
        return ret;
    }

    public Student findStudentByAlbumNumber(String albumNumber) throws IOException {
        for (Student current : this.getStudents()) {
            if (current.getAlbumNumber().equals(albumNumber)) {
                return current;
            }
        }
        return null;
    }

    public boolean removeStudentByAlbumNumber(String albumNumber) throws IOException {
        var students = this.getStudents();
        boolean removed = students.removeIf(s -> s.getAlbumNumber().equals(albumNumber));
        if (removed) {
            saveAll(students);
        }
        return removed;
    }

    public boolean updateStudent(Student updated) throws IOException {
        List<Student> students = new ArrayList<>(this.getStudents());
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getAlbumNumber().equals(updated.getAlbumNumber())) {
                students.set(i, updated);
                saveAll(students);
                return true;
            }
        }
        return false;
    }

    private void saveAll(Collection<Student> students) throws IOException {
        try (BufferedWriter b = new BufferedWriter(new FileWriter(dbFile, false))) {
            for (Student s : students) {
                b.write(s.ToString());
                b.newLine();
            }
        }
    }
}