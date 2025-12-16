import javax.swing.*;

public class assignSelectedModule {
    private JLabel codeTXT;
    private JLabel nameTXT;
    private JLabel creditsTXT;
    private JButton backButton;
    private JButton assignModuleButton;
    private JList coursesList;
    private JPanel PanelMain;
    private JLabel listTitle;

    public JPanel getPanelMain() {
        return PanelMain;
    }

    public JButton getBackButton() {
        return backButton;
    }

    public JList getCoursesList() {
        return coursesList;
    }

    public JButton getAssignModuleButton() {
        return assignModuleButton;
    }

    public JLabel getNameTXT() {
        return nameTXT;
    }

    public JLabel getCreditsTXT() {
        return creditsTXT;
    }

    public JLabel getCodeTXTField() {
        return codeTXT;
    }

    public String getCodeTXT(){
        return codeTXT.getText();
    }

    public JLabel getListTitle() {
        return listTitle;
    }
}

