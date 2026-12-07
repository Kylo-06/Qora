
package qora.attendance;

import qora.AttendanceLogin;

public class AttendanceValidator {

    public static void validate(AttendanceLogin attendance) {

        if (attendance == null) {
            throw new IllegalArgumentException(
                "Attendance information is missing."
            );
        }

        if (isEmpty(attendance.getStudentID())
                || isEmpty(attendance.getName())
                || isEmpty(attendance.getEvent())
                || isEmpty(attendance.getEventDate())
                || isEmpty(attendance.getCourse())
                || isEmpty(attendance.getYearLevel())
                || isEmpty(attendance.getSection())) {

            throw new IllegalArgumentException(
                "Please complete all required information."
            );
        }

        if (!isValidTime(attendance.getSignIn())
                || !isValidTime(attendance.getSignOut())) {

            throw new IllegalArgumentException(
                "Invalid time format. Use HH:mm."
            );
        }
    }

    private static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    private static boolean isValidTime(String time) {

        if (isEmpty(time)) {
            return true;
        }

        try {
            java.time.LocalTime.parse(time);
            return true;
        } catch (java.time.format.DateTimeParseException e) {
            return false;
        }
    }
}
