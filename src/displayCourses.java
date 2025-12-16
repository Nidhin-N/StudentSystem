import javax.swing.*;

public class displayCourses {
    private JPanel PanelMain;
    private JList coursesList;
    private JButton backButton;
    private JButton viewCourseButton;

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getViewCourseButton() {
        return viewCourseButton;
    }

    public JList getCoursesList() {
        return coursesList;
    }

    public void unselectCoursesList() {
        coursesList.clearSelection();
    }
}
