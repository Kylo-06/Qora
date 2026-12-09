package qora;

import java.io.*;
import java.util.ArrayList;

public class AttendanceStorage {

    private static final File attendance_File = Storage.getAttendanceFile();
    private static final ArrayList<AttendanceRecord> records = new ArrayList<>();

    static {
        load();
    }   // runs once when the class is first used

    public static ArrayList<AttendanceRecord> getAll() {
        return records;
    }

    public static void add(AttendanceRecord r) {
        records.add(r);
        save();
    }

    public static void save() {
        try (PrintWriter out = new PrintWriter(new FileWriter(attendance_File))) {
            for (AttendanceRecord r : records) {
                out.println(r.toFileLine());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void load() {
        if (!attendance_File.exists()) {
            return;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(attendance_File))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    records.add(AttendanceRecord.fromFileLine(line));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
