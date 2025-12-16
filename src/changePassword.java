import javax.swing.*;

public class changePassword {
    private JPanel PanelMain;
    private JPasswordField currentPassTxt;
    private JPasswordField newPassTxt;
    private JButton submitButton;
    private JButton backButton;

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public char[] getCurrentPassTxt() {
        return currentPassTxt.getPassword();
    }

    public char[] getNewPassTxt() {
        return newPassTxt.getPassword();
    }

    public JButton getSubmitButton() {
        return submitButton;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public void clearTxts(){
        newPassTxt.setText("");
        currentPassTxt.setText("");
    }
}
