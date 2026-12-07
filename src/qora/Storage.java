package qora;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Storage {

    private static final Path DATA_PATH = Paths.get(System.getProperty("user.dir"), "src", "data");
    private static final Path ACCOUNTS_PATH = DATA_PATH.resolve("accounts.txt");
    private static final Path STUDENTS_PATH = DATA_PATH.resolve("students.txt");
    private static final Path EVENTS_PATH = DATA_PATH.resolve("events.txt");
    private static final Path ATTENDANCE_PATH = DATA_PATH.resolve("attendance.txt");
    private static final Path SESSION_PATH = DATA_PATH.resolve("sessionLogs.txt");
    private static final Path ACADEMIC_PATH = DATA_PATH.resolve("academicYear.txt");

    private static final File accountFile = ACCOUNTS_PATH.toFile();
    private static final File studentFile = STUDENTS_PATH.toFile();
    private static final File eventFile = EVENTS_PATH.toFile();
    private static final File attendanceFile = ATTENDANCE_PATH.toFile();
    private static final File sessionFile = SESSION_PATH.toFile();
    private static final File academicFile = ACADEMIC_PATH.toFile();

    public static File getAccountFile() {
        return accountFile;
    }

    public static File getStudentFile() {
        return studentFile;
    }

    public static File getEventFile() {
        return eventFile;
    }

    public static File getAttendanceFile() {
        return attendanceFile;
    }

    public static File getSessionFile() {
        return sessionFile;
    }
}
