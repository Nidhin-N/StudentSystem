import javax.swing.*;

public class editSelectedCourse {
    private JPanel PanelMain;
    private JTextArea courseDescriptionTXT;
    private JTextField courseNameTXT;
    private JSpinner courseSemestersTXT;
    private JButton backButton;
    private JButton updateButton;

    public editSelectedCourse(){
        JSpinner.DefaultEditor editor = ( JSpinner.DefaultEditor ) courseSemestersTXT.getEditor();
        editor.getTextField().setEditable( false );
    }

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JTextArea getCourseDescriptionTXT() {
        return courseDescriptionTXT;
    }

    public String getCourseDescriptionString() {
        return courseDescriptionTXT.getText();
    }


    public JTextField getCourseNameTXT() {
        return courseNameTXT;
    }

    public String getCourseNameString() {
        return courseNameTXT.getText();
    }

    public int getCourseSemestersValue() {
        return (int) courseSemestersTXT.getValue();
    }

    public JSpinner getCourseSemestersTXT() {
        return courseSemestersTXT;
    }


    public JButton getBackButton() {
        return backButton;
    }

    public JButton getUpdateButton() {
        return updateButton;
    }
}
