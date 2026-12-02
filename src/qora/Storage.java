package qora;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class Storage {

    private static final Path DATA_PATH = Paths.get(System.getProperty("user.dir"), "qora.data");
    private static final Path ACCOUNTS_PATH = DATA_PATH.resolve("accounts.txt");
    private static final Path STUDENTS_PATH = DATA_PATH.resolve("students.txt");
    private static final Path EVENTS_PATH = DATA_PATH.resolve("events.txt");
    private static final Path ATTENDANCE_PATH = DATA_PATH.resolve("attendance.txt");
    private static final Path SESSION_PATH = DATA_PATH.resolve("sessionLogs.txt");

    private static final File accountFile = ACCOUNTS_PATH.toFile();
    private static final File studentFile = STUDENTS_PATH.toFile();
    private static final File eventFile = EVENTS_PATH.toFile();
    private static final File attendanceFile = ATTENDANCE_PATH.toFile();
    private static final File sessionFile = SESSION_PATH.toFile();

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

    public static boolean unlockFile(File file) {
        return file.setWritable(true);
    }

    public static void lockFile(File file) {
        if (file.exists()) {
            file.setReadOnly();
        }
    }

    public static void hideFile(File file) {
        try {
            Files.setAttribute(file.toPath(), "dos:hidden", true);
        } catch (IOException e) {
            System.out.println("File ERROR: hideFile() in Storage");
        }
    }

    public static void showFile(File file) {
        try {
            Files.setAttribute(file.toPath(), "dos:hidden", false);
        } catch (IOException e) {
            System.out.println("File ERROR: showFile() in Storage");
        }
    }
}
