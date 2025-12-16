import javax.swing.*;

public class displayModules {
    private JPanel PanelMain;
    private JList modulesList;
    private JButton backButton;
    private JButton viewModuleButton;

    public JButton getBackButton() {
        return backButton;
    }

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getViewModuleButton() {
        return viewModuleButton;
    }

    public JList getModulesList() {
        return modulesList;
    }

    public void unselectModulesList() {
        modulesList.clearSelection();
    }
}
