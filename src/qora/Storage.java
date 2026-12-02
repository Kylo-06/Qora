package qora;

import java.io.*;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class Storage {

    private static final File DATA_FOLDER = new File(System.getProperty("user.home"), "qora.data");
    private static final File ACCOUNTS_FILE = new File(DATA_FOLDER, "accounts.txt");
    private static final File STUDENTS_FILE = new File(DATA_FOLDER, "students.txt");
    private static final File EVENTS_FILE = new File(DATA_FOLDER, "events.txt");
    private static final File ATTENDANCE_FILE = new File(DATA_FOLDER, "attendance.txt");
    private static final File LOGS_FILE = new File(DATA_FOLDER, "sessionLogs.txt");

    public static class Account {

        public String accountID, username, password, role;

        public Account(String accountID, String username, String password, String role) {
            this.accountID = accountID;
            this.username = username;
            this.password = password;
            this.role = role;
        }
    }

    public static class Student {

        public String studentID, fullName, course, yearLevel, section;

        public Student(String studentID, String fullName, String course, String yearLevel, String section) {
            this.studentID = studentID;
            this.fullName = fullName;
            this.course = course;
            this.yearLevel = yearLevel;
            this.section = section;

        }
    }

    public static class Event {

        public String eventID, eventName, date, venue;
        public boolean countAbsences;

        public Event(String eventID, String eventName, String date, String venue, boolean countAbsences) {
            this.eventID = eventID;
            this.eventName = eventName;
            this.date = date;
            this.venue = venue;
            this.countAbsences = countAbsences;
        }
    }

    public static class Attendance {

        public String attendanceID, studentID, eventID;
        public String signIn, signOut, status;

        public Attendance(String attendanceID, String studentID, String eventID, String signIn, String signOut, String status) {
            this.attendanceID = attendanceID;
            this.studentID = studentID;
            this.eventID = eventID;
            this.signIn = signIn;
            this.signOut = signOut;
            this.status = status;
        }
    }
}
