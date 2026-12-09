package qora;

public class Student {

    private String studentID, name, course, yearLevel, section;
    private int absences;

    public Student(String studentID, String name, String course, String yearLevel, String section, int absences) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
        this.yearLevel = yearLevel;
        this.section = section;
        this.absences = absences;
    }

    public String toFileString() {
        return studentID + "," + name + "," + course + "," + yearLevel + "," + section + "," + absences;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setYearLevel(String yearLevel) {
        this.yearLevel = yearLevel;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public void setAbsences(int absences) {
        this.absences = absences;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public String getYearLevel() {
        return yearLevel;
    }

    public String getSection() {
        return section;
    }

    public int getAbsences() {
        return absences;
    }
}
