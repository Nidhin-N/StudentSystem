import javax.swing.*;

public class createModule {
    private JPanel PanelMain;
    private JTextField moduleNameTXT;
    private JButton backButton;
    private JButton createModuleButton;
    private JComboBox creditsTXT;



    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JButton getCreateModuleButton() {
        return createModuleButton;
    }

    public JComboBox getCreditsTXT() {
        return creditsTXT;
    }

    public JTextField getModuleNameTXT() {
        return moduleNameTXT;
    }

    public String getModuleNameString(){
        return moduleNameTXT.getText();
    }

    public String getCreditsString(){
        return (String) creditsTXT.getSelectedItem();
    }

    public void clearTXTS(){
        moduleNameTXT.setText("");
        creditsTXT.setSelectedIndex(0);
    }
}
