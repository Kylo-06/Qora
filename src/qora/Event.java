package qora;

public class Event {

    private String eventName, date, venue, status, academicYear;
    private boolean countAbsences;

    public Event(String eventName, String date, String venue, String status, String academicYear, boolean countAbsences) {
        this.eventName = eventName;
        this.date = date;
        this.venue = venue;
        this.status = status;
        this.countAbsences = countAbsences;
    }

    public String toFileString() {
        return eventName + "," + date + "," + venue + "," + status + "," + countAbsences;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isCountAbsences() {
        return countAbsences;
    }

    public String getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }

    public void setCountAbsences(boolean countAbsences) {
        this.countAbsences = countAbsences;
    }
}
