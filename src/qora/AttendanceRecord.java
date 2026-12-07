package qora;

public class AttendanceRecord {
    private String studentId, name, event, eventDate;
    private String course, yearLevel, section;
    private String signIn, signOut, status;

    public AttendanceRecord(String studentId, String name, String event, String eventDate,
                            String course, String yearLevel, String section,
                            String signIn, String signOut, String status) {
        this.studentId = studentId; this.name = name; this.event = event;
        this.eventDate = eventDate; this.course = course; this.yearLevel = yearLevel;
        this.section = section; this.signIn = signIn; this.signOut = signOut;
        this.status = status;
    }

    public String getStudentId() { return studentId; }
    public String getName()      { return name; }
    public String getEvent()     { return event; }
    public String getEventDate() { return eventDate; }
    public String getCourse()    { return course; }
    public String getYearLevel() { return yearLevel; }
    public String getSection()   { return section; }
    public String getSignIn()    { return signIn; }
    public String getSignOut()   { return signOut; }
    public String getStatus()    { return status; }

    public void setSignOut(String signOut) { this.signOut = signOut; }
    public void setStatus(String status)   { this.status = status; }

    // One line in the save file
    public String toFileLine() {
        return String.join("|", studentId, name, event, eventDate, course,
                           yearLevel, section, signIn, signOut, status);
    }

    public static AttendanceRecord fromFileLine(String line) {
        String[] p = line.split("\\|", -1);
        return new AttendanceRecord(p[0], p[1], p[2], p[3], p[4], p[5], p[6], p[7], p[8], p[9]);
    }
}