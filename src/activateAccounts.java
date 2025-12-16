import javax.swing.*;

public class activateAccounts {
    private JPanel PanelMain;
    private JList deactivatedUsers;
    private JButton backButton;
    private JButton activateAccountButton;

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getActivateAccountButton() {
        return activateAccountButton;
    }

    public JList<String> getDeactivatedUsers() {
        return deactivatedUsers;
    }
}
