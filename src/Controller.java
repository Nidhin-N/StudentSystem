import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
public class Controller {
    private ModelUser mu;
    private SignUp vs;
    private Login vl;
    private stu student;
    private lecture lecturer;
    private manage manager;
    private changePassword changePassword;

    private ApproveUsers ApproveUsers;

    private manageUsers manageUsers;

    private activateAccounts activateAccounts;

    private deactivateAccounts deactivateAccounts;

    private manageCourses manageCourses;

    private addCourse addCourse;

    private displayCourses displayCourses;

    public Controller (ModelUser mu, SignUp vs, Login vl, stu student, lecture lecturer, manage manager, changePassword changePassword, ApproveUsers ApproveUsers, manageUsers manageUsers, activateAccounts activateAccounts, deactivateAccounts deactivateAccounts, manageCourses manageCourses, addCourse addCourse, displayCourses displayCourses){
        this.mu = mu;
        this.vs = vs;
        this.vl = vl;
        this.student = student;
        this.lecturer = lecturer;
        this.manager = manager;
        this.changePassword = changePassword;
        this.ApproveUsers = ApproveUsers;
        this.manageUsers = manageUsers;
        this.activateAccounts = activateAccounts;
        this.deactivateAccounts = deactivateAccounts;
        this.manageCourses = manageCourses;
        this.addCourse = addCourse;
        this.displayCourses = displayCourses;
    }
    public void initialiseController(){
//Add actionListener to ClearButton in the ViewSignup GUI
        vs.getClearButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vs.clearTxts();} });
//add actionListener to SignupButton in the ViewSignup GUI
        vs.getSignupButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String userType = "Student";
                    String qualification = "None";

                    if (vs.getfName().equals("")){
                        JOptionPane.showMessageDialog(null, "Please enter a forename.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                    if (vs.getsName().equals("")){
                        JOptionPane.showMessageDialog(null, "Please enter a surname.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                    if (vs.getDOB().equals("")){
                        JOptionPane.showMessageDialog(null, "Please enter a date of birth.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                    if (vs.getGender().equals("")){
                        JOptionPane.showMessageDialog(null, "Please enter a gender.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                    if (vs.getEmail().equals("")){
                        JOptionPane.showMessageDialog(null, "Please enter a email.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }
                    if (vs.getPassword().equals("")){
                        JOptionPane.showMessageDialog(null, "Please enter a password.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }

                    if (!vs.getQualification().getSelectedItem().equals("None")){
                        userType = "Lecturer";
                        qualification = vs.getQualification().getSelectedItem().toString();
                    }

                    if (mu.addUser(vs.getfName(),vs.getsName(),vs.getDOB(), vs.getGender(),vs.getEmail(),vs.getPassword(), userType, qualification)) {
                        JOptionPane.showMessageDialog(null, "User " + vs.getfName()+ " " + vs.getsName() + " has signed up successfully!", "Info.", JOptionPane.INFORMATION_MESSAGE);
                        // clear text fields for the next sing-up operation
                        vs.clearTxts();
                        MyApp.getFrame().setVisible(false);
                        MyApp.getFrame().setContentPane(vl.getPanelMain());
                        MyApp.getFrame().pack();
                        MyApp.getFrame().setVisible(true);
                    }
                } catch (SQLException ex) {throw new
                        RuntimeException(ex);}}});
//Add actionListener to SignUp Button in the ViewLogin GUI

        vl.getSignupButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                    vs.getPanelMain();} });
//Add actionListener to Login Button in the SignUp GUI
        vs.getSignupButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vl.getPanelMain();} });
        //Add actionListener to Login Button in the Login GUI
        vl.getShowLoginButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (mu.login(vl.getEmail(), vl.getPassword())) {
                        if(mu.getValidUser() == 0){
                            JOptionPane.showMessageDialog(null, "Login failed, waiting for approval.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                        }
                        else {
                            JOptionPane.showMessageDialog(null, "Login successful", "Info.", JOptionPane.INFORMATION_MESSAGE);
                            MyApp.getFrame().setVisible(false);
                            if(mu.getUserType().equals("Student")){
                                MyApp.getFrame().setContentPane(student.getPanelMain());
                            } else if (mu.getUserType().equals("Lecturer")) {
                                MyApp.getFrame().setContentPane(lecturer.getPanelMain());
                            }
                            else{
                                MyApp.getFrame().setContentPane(manager.getPanelMain());
                            }
                            MyApp.getFrame().pack();
                            MyApp.getFrame().setVisible(true);
                            vl.clearTxts();
                        }
                    }
                    else {
                        JOptionPane.showMessageDialog(null,"Invalid login credentials","Alert",JOptionPane.ERROR_MESSAGE);
                        vl.clearTxts();
                    }
                } catch (SQLException ex) {throw new
                        RuntimeException(ex);}}});}
}
