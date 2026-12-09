package qora;

import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Main {

    JFrame frame;
    JPanel panel;
    CardLayout cLayout;

    Login login;
    ManageStudent student;
    ManageEvent event;
    ManageAttendance attendance;

    public Main() {
        frame = new JFrame("Qora");

        cLayout = new CardLayout();
        panel = new JPanel(cLayout);

        login = new Login(this);
        student = new ManageStudent(this);
        event = new ManageEvent(this);
        attendance = new ManageAttendance(this);

        panel.add(login, "login");
        panel.add(student, "student");
        panel.add(event, "event");
        panel.add(attendance, "attendance");

        frame.add(panel);

        frame.setSize(1100, 700);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void showPage(String page) {
        cLayout.show(panel, page);
    }

    public ManageEvent getManageEvent() {
        return event;
    }

    public ManageStudent getManageStudent() {
        return student;
    }

    public ManageAttendance getManageAttendance() {
        return attendance;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main();
        });
    }
}
