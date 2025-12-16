import javax.swing.*;

public class displayUsers {
    private JPanel PanelMain;
    private JList studentsList;
    private JButton backButton;
    private JButton enrolStudentButton;
    private JLabel userSubHeader;

    public JButton getEnrolStudentButton() {
        return enrolStudentButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JList getStudentsList() {
        return studentsList;
    }

    public JLabel getUserSubHeader() {
        return userSubHeader;
    }
}
