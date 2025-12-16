import javax.swing.*;

public class Login {
    private JPanel PanelMain;
    private JTextField email_txt;
    private JPasswordField password_txt;
    private JButton signUpButton;
    private JButton loginButton;

    public String getEmail() {
        return email_txt.getText();}
    public String getPassword(){
        return password_txt.getText();
    }

    public JPanel getPanelMain() {
        return PanelMain;}

    public JButton getSignupButton() {
        return signUpButton;}


    public JButton getShowLoginButton() {
        return loginButton;}
    public void clearTxts() {
        email_txt.setText("");
        password_txt.setText("");
    }

}
