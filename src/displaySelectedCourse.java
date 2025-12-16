import javax.swing.*;

public class displaySelectedCourse {
    private JPanel PanelMain;
    private JTextArea courseDescriptionTXT;
    private JLabel courseCodeTXT;
    private JLabel courseNameTXT;
    private JLabel courseSemestersTXT;
    private JList moduleList;
    private JButton backButton;

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JTextArea getCourseDescriptionTXT() {
        return courseDescriptionTXT;
    }

    public JLabel getCourseCodeTXT() {
        return courseCodeTXT;
    }

    public JLabel getCourseNameTXT() {
        return courseNameTXT;
    }

    public JLabel getCourseSemestersTXT() {
        return courseSemestersTXT;
    }

    public JList getModuleList() {
        return moduleList;
    }

    public JButton getBackButton() {
        return backButton;
    }
}
