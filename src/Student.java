import java.util.Objects;
public class Student {
    private int studentId;
    private String studentName;
    private String major;

    public Student(int studentId, String studentName, String major) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.major = major;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getMajor() {
        return major;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId +
                ", Name: " + studentName +
                ", Major: " + major;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) return false;
        Student s = (Student) obj;
        return studentId == s.studentId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
