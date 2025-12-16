import javax.swing.*;

public class editSelectedModule {
    private JPanel PanelMain;
    private JButton backButton;
    private JComboBox creditsTXT;
    private JButton updateModuleButton;
    private JTextField nameTXT;
    private JTextField codeTXT;

    public JButton getBackButton() {
        return backButton;
    }

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getUpdateModuleButton() {
        return updateModuleButton;
    }

    public String getNameTXT(){
        return nameTXT.getText();
    }

    public JTextField getNameTXTField(){
        return nameTXT;
    }

    public JComboBox getCreditsTXTField() {
        return creditsTXT;
    }

    public String getCreditsTXT(){
        return (String) creditsTXT.getSelectedItem();
    }

    public JTextField getCodeTXTField() {
        return codeTXT;
    }

    public String getCodeTXT() {
        return codeTXT.getText();
    }
}
