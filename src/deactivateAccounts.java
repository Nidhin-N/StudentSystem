import javax.swing.*;

public class deactivateAccounts {
    private JPanel PanelMain;
    private JList activatedUsers;
    private JButton backButton;
    private JButton deactivateAccountButton;

    public JButton getBackButton() {
        return backButton;
    }

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getDeactivateAccountButton() {
        return deactivateAccountButton;
    }

    public JList getActivatedUsers() {
        return activatedUsers;
    }
}
