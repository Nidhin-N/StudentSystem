import javax.swing.*;

public class displayStudents {
    private JPanel PanelMain;
    private JLabel moduleSubHeader;
    private JList studentsList;
    private JButton backButton;
    private JButton updateExamRecordButton;

    public JList getStudentsList() {
        return studentsList;
    }

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JLabel getModuleSubHeader() {
        return moduleSubHeader;
    }

    public String getModuleSubHeaderTXT(){
        return moduleSubHeader.getText();
    }

    public JButton getUpdateExamRecordButton() {
        return updateExamRecordButton;
    }
}
