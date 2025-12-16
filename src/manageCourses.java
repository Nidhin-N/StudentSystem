import javax.swing.*;

public class manageCourses {
    private JPanel PanelMain;
    private JButton createNewCourseButton;
    private JButton displayCourseDetailsButton;
    private JButton updateCourseDetailsButton;
    private JButton backButton;

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getCreateNewCourseButton() {
        return createNewCourseButton;
    }

    public JButton getDisplayCourseDetailsButton() {
        return displayCourseDetailsButton;
    }

    public JButton getUpdateCourseDetailsButton() {
        return updateCourseDetailsButton;
    }
}
