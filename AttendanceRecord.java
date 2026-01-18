import java.time.LocalDate;

public class AttendanceRecord {
    private final int studentId;
    private final LocalDate date;
    private final boolean present;

    public AttendanceRecord(int studentId, LocalDate date, boolean present) {
        this.studentId = studentId;
        this.date = date;
        this.present = present;
    }

    public int getStudentId() {
        return studentId;
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isPresent() {
        return present;
    }

    @Override
    public String toString() {
        return "StudentId=" + studentId + ", date=" + date + ", present=" + (present ? "Present" : "Absent");
    }
}
