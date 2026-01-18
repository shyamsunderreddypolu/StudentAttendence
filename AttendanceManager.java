import java.time.LocalDate;
import java.util.*;

public class AttendanceManager {
    private final Map<Integer, Student> students = new LinkedHashMap<>();
    // date -> (studentId -> present)
    private final Map<LocalDate, Map<Integer, Boolean>> attendance = new TreeMap<>();
    private int nextStudentId = 1;

    public static void main(String[] args) {
        new AttendanceManager().run();
    }

    private void run() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    addStudentFlow(sc);
                    break;
                case "2":
                    listStudents();
                    break;
                case "3":
                    markAttendanceFlow(sc);
                    break;
                case "4":
                    viewDailyReportFlow(sc);
                    break;
                case "5":
                    viewStudentReportFlow(sc);
                    break;
                case "0":
                    System.out.println("Exiting. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Try again.\n");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== Attendance Manager ===");
        System.out.println("1. Add student");
        System.out.println("2. List students");
        System.out.println("3. Mark attendance");
        System.out.println("4. View daily report");
        System.out.println("5. View student report");
        System.out.println("0. Exit");
    }

    private void addStudentFlow(Scanner sc) {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        int id = nextStudentId++;
        Student s = new Student(id, name);
        students.put(id, s);
        System.out.println("Added: " + s);
    }

    private void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }
        System.out.println("-- Students --");
        for (Student s : students.values()) {
            System.out.println(s);
        }
    }

    private void markAttendanceFlow(Scanner sc) {
        if (students.isEmpty()) {
            System.out.println("Add students first.");
            return;
        }
        LocalDate date = askForDate(sc, LocalDate.now());
        listStudents();
        System.out.print("Enter student id to mark: ");
        String sidStr = sc.nextLine().trim();
        Integer sid = parseIntSafe(sidStr);
        if (sid == null || !students.containsKey(sid)) {
            System.out.println("Invalid student id.");
            return;
        }
        System.out.print("Present? (y/n): ");
        String yn = sc.nextLine().trim().toLowerCase(Locale.ROOT);
        while (!(yn.startsWith("y") || yn.startsWith("n"))) {
            System.out.print("Please enter 'y' or 'n': ");
            yn = sc.nextLine().trim().toLowerCase(Locale.ROOT);
        }
        boolean present = yn.startsWith("y");

        Map<Integer, Boolean> existingDay = attendance.get(date);
        if (existingDay != null && existingDay.containsKey(sid)) {
            System.out.print("An entry already exists for this student on this date. Overwrite? (y/n): ");
            String confirm = sc.nextLine().trim().toLowerCase(Locale.ROOT);
            while (!(confirm.startsWith("y") || confirm.startsWith("n"))) {
                System.out.print("Please enter 'y' or 'n': ");
                confirm = sc.nextLine().trim().toLowerCase(Locale.ROOT);
            }
            if (!confirm.startsWith("y")) {
                System.out.println("Keeping existing value. No changes made.");
                return;
            }
        }
        markAttendance(date, sid, present);
        System.out.println("Recorded: " + date + ", " + students.get(sid).getName() + ": " + (present ? "Present" : "Absent"));
    }

    private void viewDailyReportFlow(Scanner sc) {
        if (students.isEmpty()) {
            System.out.println("Add students first.");
            return;
        }
        LocalDate date = askForDate(sc, LocalDate.now());
        viewDailyReport(date);
    }

    private void viewStudentReportFlow(Scanner sc) {
        if (students.isEmpty()) {
            System.out.println("Add students first.");
            return;
        }
        listStudents();
        System.out.print("Enter student id: ");
        Integer sid = parseIntSafe(sc.nextLine().trim());
        if (sid == null || !students.containsKey(sid)) {
            System.out.println("Invalid student id.");
            return;
        }
        viewStudentReport(sid);
    }

    private LocalDate askForDate(Scanner sc, LocalDate defaultDate) {
        System.out.print("Enter date (YYYY-MM-DD) or blank for today: ");
        String input = sc.nextLine().trim();
        if (input.isEmpty()) return defaultDate;
        try {
            return LocalDate.parse(input);
        } catch (Exception e) {
            System.out.println("Invalid date. Using today.");
            return defaultDate;
        }
    }

    private Integer parseIntSafe(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Exception e) {
            return null;
        }
    }

    private void markAttendance(LocalDate date, int studentId, boolean present) {
        Map<Integer, Boolean> day = attendance.computeIfAbsent(date, d -> new LinkedHashMap<>());
        day.put(studentId, present);
    }

    private void viewDailyReport(LocalDate date) {
        System.out.println("-- Attendance for " + date + " --");
        Map<Integer, Boolean> day = attendance.getOrDefault(date, Collections.emptyMap());
        for (Student s : students.values()) {
            String status = day.containsKey(s.getId()) ? (day.get(s.getId()) ? "Present" : "Absent") : "Not Marked";
            System.out.println(s + ": " + status);
        }
    }

    private void viewStudentReport(int studentId) {
        Student s = students.get(studentId);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("-- Report for " + s + " --");
        int presentCount = 0;
        int absentCount = 0;
        for (Map.Entry<LocalDate, Map<Integer, Boolean>> e : attendance.entrySet()) {
            Map<Integer, Boolean> day = e.getValue();
            if (day.containsKey(studentId)) {
                boolean present = Boolean.TRUE.equals(day.get(studentId));
                if (present) presentCount++; else absentCount++;
                System.out.println(e.getKey() + ": " + (present ? "Present" : "Absent"));
            }
        }
        int marked = presentCount + absentCount;
        System.out.println("Total marked: " + marked + ", Present: " + presentCount + ", Absent: " + absentCount);
        if (marked == 0) {
            System.out.println("No attendance marked yet for this student.");
        }
    }
}
