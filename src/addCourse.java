import javax.swing.*;

public class addCourse {
    private JPanel PanelMain;
    private JTextField courseNameTXT;
    private JButton backButton;
    private JButton addCourseButton;
    private JTextArea courseDescriptionTXT;
    private JSpinner courseSemestersTXT;

    public addCourse(){
        JSpinner.DefaultEditor editor = ( JSpinner.DefaultEditor ) courseSemestersTXT.getEditor();
        editor.getTextField().setEditable( false );
    }

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public String getCourseNameTXT() {
        return courseNameTXT.getText();
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getAddCourseButton() {
        return addCourseButton;
    }

    public String getCourseDescriptionTXT() {
        return courseDescriptionTXT.getText();
    }

    public void clearTXTS(){
        courseNameTXT.setText("");
        courseDescriptionTXT.setText("");
        courseSemestersTXT.setValue(0);
    }
    public int getCourseSemestersValue() {
        return (int) courseSemestersTXT.getValue();
    }
}
