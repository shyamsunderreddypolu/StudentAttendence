# Attendance Console App (Java)

A simple console application to manage students and attendance with a looped menu.

## Features
- Add students
- List students
- Mark attendance (present/absent) per date
- View daily report
- View per-student report

## Requirements
- Java 8+ (for `java.time.LocalDate`)

## Compile
Open a terminal in the project folder and run:

```bash
javac *.java
```

## Run
```bash
java AttendanceManager
```

## Notes
- When marking attendance, press Enter to use today's date.
- Student IDs are auto-incremented starting at 1.
