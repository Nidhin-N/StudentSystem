import javax.swing.*;

public class ApproveUsers {
    private JPanel PanelMain;
    private JButton approveButton;
    private JButton denyButton;
    private JLabel userID;
    private JLabel fName;
    private JLabel sName;
    private JLabel DOB;
    private JLabel gender;
    private JLabel email;
    private JLabel userType;
    private JLabel qualification;
    private JButton backButton;


    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getApproveButton() {
        return approveButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getDenyButton() {
        return denyButton;
    }

    public JLabel getDOB() {
        return DOB;
    }

    public JLabel getEmail() {
        return email;
    }

    public JLabel getfName() {
        return fName;
    }

    public JLabel getGender() {
        return gender;
    }

    public JLabel getQualification() {
        return qualification;
    }

    public JLabel getUserID() {
        return userID;
    }

    public JLabel getsName() {
        return sName;
    }

    public JLabel getUserType() {
        return userType;
    }
}
