import javax.swing.*;

public class lecture {
    private JPanel PanelMain;
    private JButton changePasswordButton;
    private JButton updateModuleInformationButton;
    private JButton uploadOrUpdateModuleButton;
    private JButton displayEnrolledStudentsButton;
    private JButton updateExamRecordButton;

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getChangePasswordButton() {
        return changePasswordButton;
    }

    public JButton getDisplayEnrolledStudentsButton() {
        return displayEnrolledStudentsButton;
    }

    public JButton getUpdateExamRecordButton() {
        return updateExamRecordButton;
    }

    public JButton getUpdateModuleInformationButton() {
        return updateModuleInformationButton;
    }

    public JButton getUploadOrUpdateModuleButton() {
        return uploadOrUpdateModuleButton;
    }
}
