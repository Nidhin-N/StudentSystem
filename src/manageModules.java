import javax.swing.*;

public class manageModules {
    private JPanel PanelMain;
    private JButton createNewModuleButton;
    private JButton displayModuleDetailsButton;
    private JButton updateModuleDetailsButton;
    private JButton backButton;
    private JButton assignModuleToCourseButton;

    public JButton getBackButton() {
        return backButton;
    }

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getAssignModuleToCourseButton() {
        return assignModuleToCourseButton;
    }

    public JButton getCreateNewModuleButton() {
        return createNewModuleButton;
    }

    public JButton getDisplayModuleDetailsButton() {
        return displayModuleDetailsButton;
    }

    public JButton getUpdateModuleDetailsButton() {
        return updateModuleDetailsButton;
    }
}
