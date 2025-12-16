import javax.swing.*;

public class SignUp {
    private JPanel PanelMain;
    private JTextField fName_txt;
    private JTextField sName_txt;
    private JTextField email_txt;
    private JTextField gender_txt;
    private JTextField DOB_txt;
    private JPasswordField password_field;
    private JButton clearButton;
    private JButton signUpButton;
    private JButton loginButton;
    private JComboBox qualification;

    public String getfName() {
        return fName_txt.getText();}
    public String getsName() {
        return sName_txt.getText();}
    public String getEmail() {
        return email_txt.getText();}
    public String getGender() {
        return gender_txt.getText();}
    public String getDOB() {
        return DOB_txt.getText();}
    public String getPassword() {
        return password_field.getText();}
    // This methods clears up the text fields.
    public void clearTxts(){
        fName_txt.setText("");
        sName_txt.setText("");
        email_txt.setText("");
        gender_txt.setText("");
        DOB_txt.setText("");
        password_field.setText("");
        qualification.setSelectedIndex(0);
        fName_txt.grabFocus();}

    public JPanel getPanelMain() {
        return PanelMain;}

    public JButton getSignupButton() {
        return signUpButton;}

    public JButton getClearButton() {
        return clearButton;}

    public JButton getShowLoginButton() {
        return loginButton;}

    public JComboBox getQualification() {
        return qualification;
    }

}


