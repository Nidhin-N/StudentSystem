//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.sql.Blob;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.filechooser.FileNameExtensionFilter;

public class MyApp {
    public static JFrame frame = new JFrame("Sample App");
    private static String previousFrame = "";
    private static List<user> usersList = new ArrayList();
    public static ModelUser mu = new ModelUser();
    public static SignUp vs = new SignUp();
    public static Login vl = new Login();
    public static stu student = new stu();
    public static lecture lecturer = new lecture();
    public static manage manager = new manage();
    public static changePassword changePassword = new changePassword();
    public static ApproveUsers ApproveUsers = new ApproveUsers();
    public static manageUsers manageUsers = new manageUsers();
    public static manageCourses manageCourses = new manageCourses();
    public static addCourse addCourse = new addCourse();
    public static displayCourses displayCourses = new displayCourses();
    public static displayDecision displayDecision = new displayDecision();
    public static manageModules manageModules = new manageModules();
    public static displaySelectedCourse displaySelectedCourse = new displaySelectedCourse();
    public static editSelectedCourse editSelectedCourse = new editSelectedCourse();
    public static createModule createModule = new createModule();
    public static displayModules displayModules = new displayModules();
    public static displaySelectedModule displaySelectedModule = new displaySelectedModule();
    public static editSelectedModule editSelectedModule = new editSelectedModule();
    public static assignSelectedModule assignSelectedModule = new assignSelectedModule();
    public static resetUserPassword resetUserPassword = new resetUserPassword();
    public static displayUsers displayUsers = new displayUsers();
    public static displayStudents displayStudents = new displayStudents();
    public static buisnessRules buisnessRules = new buisnessRules();
    private static int selectedUserID = 0;
    private static String selectedCourseName = "";
    private static String manageCourseOption = "";
    private static String selectedModuleName = "";
    private static String manageUserOption = "";
    public static activateAccounts activateAccounts = new activateAccounts();
    public static deactivateAccounts deactivateAccounts = new deactivateAccounts();


    public static void main(String[] args) {
        Controller c = new Controller(mu, vs, vl, student, lecturer, manager, changePassword, ApproveUsers, manageUsers, activateAccounts, deactivateAccounts, manageCourses, addCourse, displayCourses);
        c.initialiseController();
        frame.setContentPane(vl.getPanelMain());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(true);
        vl.getSignupButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(vs.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        vs.getShowLoginButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(vl.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        manager.getChangePasswordButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                previousFrame = "manager";
                frame.setVisible(false);
                frame.setContentPane(changePassword.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        lecturer.getChangePasswordButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                previousFrame = "lecturer";
                frame.setVisible(false);
                frame.setContentPane(changePassword.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        student.getChangePasswordButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                previousFrame = "student";
                frame.setVisible(false);
                frame.setContentPane(changePassword.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        changePassword.getSubmitButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String currentPass = new String(changePassword.getCurrentPassTxt());
                    String newPass = new String(changePassword.getNewPassTxt());
                    if (mu.updatePassword(0, currentPass, newPass)) {
                        JOptionPane.showMessageDialog((Component) null, "Password successfully changed..", "Info.", 1);
                        if (previousFrame.equals("student")) {
                            frame.setVisible(false);
                            frame.setContentPane(student.getPanelMain());
                            frame.pack();
                            frame.setVisible(true);
                        } else if (previousFrame.equals("lecturer")) {
                            frame.setVisible(false);
                            frame.setContentPane(lecturer.getPanelMain());
                            frame.pack();
                            frame.setVisible(true);
                        } else {
                            frame.setVisible(false);
                            frame.setContentPane(manager.getPanelMain());
                            frame.pack();
                            frame.setVisible(true);
                        }

                        changePassword.clearTxts();
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "Password not changed.", "Alert", 0);
                        changePassword.clearTxts();
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        changePassword.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (previousFrame.equals("student")) {
                    frame.setVisible(false);
                    frame.setContentPane(student.getPanelMain());
                    frame.pack();
                    frame.setVisible(true);
                } else if (previousFrame.equals("lecturer")) {
                    frame.setVisible(false);
                    frame.setContentPane(lecturer.getPanelMain());
                    frame.pack();
                    frame.setVisible(true);
                } else {
                    frame.setVisible(false);
                    frame.setContentPane(manager.getPanelMain());
                    frame.pack();
                    frame.setVisible(true);
                }

                changePassword.clearTxts();
            }
        });
        manager.getApproveUsersButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    usersList = mu.loadUnapprovedUsers();
                    if (usersList.size() > 0) {
                        user currentUser = (user) usersList.get(0);
                        ApproveUsers.getUserID().setText(currentUser.getUserID());
                        ApproveUsers.getfName().setText(currentUser.getfName());
                        ApproveUsers.getsName().setText(currentUser.getsName());
                        ApproveUsers.getDOB().setText(currentUser.getDOB());
                        ApproveUsers.getGender().setText(currentUser.getGender());
                        ApproveUsers.getEmail().setText(currentUser.getEmail());
                        ApproveUsers.getUserType().setText(currentUser.getUserType());
                        ApproveUsers.getQualification().setText(currentUser.getQualification());
                        frame.setVisible(false);
                        frame.setContentPane(ApproveUsers.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "No users currently waiting to be approved.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        ApproveUsers.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manager.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        ApproveUsers.getApproveButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    usersList = mu.loadUnapprovedUsers();
                    mu.approveUser((user) usersList.get(0));
                    usersList = mu.loadUnapprovedUsers();
                    if (usersList.size() > 0) {
                        user currentUser = (user) usersList.get(0);
                        ApproveUsers.getUserID().setText(currentUser.getUserID());
                        ApproveUsers.getfName().setText(currentUser.getfName());
                        ApproveUsers.getsName().setText(currentUser.getsName());
                        ApproveUsers.getDOB().setText(currentUser.getDOB());
                        ApproveUsers.getGender().setText(currentUser.getGender());
                        ApproveUsers.getEmail().setText(currentUser.getEmail());
                        ApproveUsers.getUserType().setText(currentUser.getUserType());
                        ApproveUsers.getQualification().setText(currentUser.getQualification());
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "No more users waiting for approval.", "Info.", 1);
                        frame.setVisible(false);
                        frame.setContentPane(manager.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        ApproveUsers.getDenyButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    usersList = mu.loadUnapprovedUsers();
                    mu.denyUser((user) usersList.get(0));
                    usersList = mu.loadUnapprovedUsers();
                    if (usersList.size() > 0) {
                        user currentUser = (user) usersList.get(0);
                        ApproveUsers.getUserID().setText(currentUser.getUserID());
                        ApproveUsers.getfName().setText(currentUser.getfName());
                        ApproveUsers.getsName().setText(currentUser.getsName());
                        ApproveUsers.getDOB().setText(currentUser.getDOB());
                        ApproveUsers.getGender().setText(currentUser.getGender());
                        ApproveUsers.getEmail().setText(currentUser.getEmail());
                        ApproveUsers.getUserType().setText(currentUser.getUserType());
                        ApproveUsers.getQualification().setText(currentUser.getQualification());
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "No more users waiting for approval.", "Info.", 1);
                        frame.setVisible(false);
                        frame.setContentPane(manager.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        manager.getManageCurrentUsersButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manageUsers.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        manageUsers.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manager.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        manageUsers.getActivateUserAccountsButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    usersList = mu.loadDeactivatedUsers();
                    if (usersList.size() > 0) {
                        JList list = activateAccounts.getDeactivatedUsers();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        for (user user : usersList) {
                            newListModel.addElement(user.getUserID() + ", " + user.getfName() + ", " + user.getsName() + ", " + user.getUserType());
                        }
                        list.setModel(newListModel);
                        handleUserListSelection(list, usersList);
                        frame.setVisible(false);
                        frame.setContentPane(activateAccounts.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "No users with deactivated accounts.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        activateAccounts.getActivateAccountButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (selectedUserID != 0) {
                        mu.activateUserAccount(selectedUserID);
                        JOptionPane.showMessageDialog((Component) null, "Users' account has been activated.", "Info.", 1);
                        usersList = mu.loadDeactivatedUsers();
                        if (usersList.size() > 0) {
                            JList list = activateAccounts.getDeactivatedUsers();
                            DefaultListModel<String> newListModel = new DefaultListModel();
                            for (user user : usersList) {
                                newListModel.addElement(user.getUserID() + ", " + user.getfName() + ", " + user.getsName() + ", " + user.getUserType());
                            }
                            list.setModel(newListModel);
                            handleUserListSelection(list, usersList);
                        } else {
                            frame.setVisible(false);
                            frame.setContentPane(manageUsers.getPanelMain());
                            frame.pack();
                            frame.setVisible(true);
                        }
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "User account not selected.", "Info.", 1);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

                selectedUserID = 0;
            }
        });
        activateAccounts.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manageUsers.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        manageUsers.getDeactivateUserAccountsButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    usersList = mu.loadActivatedUsers();
                    if (usersList.size() > 0) {
                        JList list = deactivateAccounts.getActivatedUsers();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        for (user user : usersList) {
                            newListModel.addElement(user.getUserID() + ", " + user.getfName() + ", " + user.getsName() + ", " + user.getUserType());
                        }
                        list.setModel(newListModel);
                        handleUserListSelection(list, usersList);
                        frame.setVisible(false);
                        frame.setContentPane(deactivateAccounts.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "No users with activated accounts.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        deactivateAccounts.getDeactivateAccountButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (selectedUserID != 0) {
                        mu.deactivateUserAccount(selectedUserID);
                        JOptionPane.showMessageDialog((Component) null, "Users' account has been deactivated.", "Info.", 1);
                        usersList = mu.loadActivatedUsers();
                        if (usersList.size() > 0) {
                            JList list = deactivateAccounts.getActivatedUsers();
                            DefaultListModel<String> newListModel = new DefaultListModel();
                            for (user user : usersList) {
                                newListModel.addElement(user.getUserID() + ", " + user.getfName() + ", " + user.getsName() + ", " + user.getUserType());
                            }
                            list.setModel(newListModel);
                            handleUserListSelection(list, usersList);
                        } else {
                            frame.setVisible(false);
                            frame.setContentPane(manageUsers.getPanelMain());
                            frame.pack();
                            frame.setVisible(true);
                        }
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "User account not selected.", "Info.", 1);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

                selectedUserID = 0;
            }
        });
        deactivateAccounts.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manageUsers.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        manager.getManageCoursesButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manageCourses.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        manageCourses.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manager.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        manageCourses.getCreateNewCourseButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(addCourse.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        addCourse.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addCourse.clearTXTS();
                frame.setVisible(false);
                frame.setContentPane(manageCourses.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        addCourse.getAddCourseButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (addCourse.getCourseNameTXT().equals("")) {
                        JOptionPane.showMessageDialog((Component) null, "Can not add a course. Course name is blank.", "Info.", 1);
                    } else if (addCourse.getCourseDescriptionTXT().equals("")) {
                        JOptionPane.showMessageDialog((Component) null, "Can not add a course. Course description is blank.", "Info.", 1);
                    } else if (addCourse.getCourseSemestersValue() <= 0) {
                        JOptionPane.showMessageDialog((Component) null, "Can not add a course. Course must have more than 0 semesters.", "Info.", 1);
                    } else {
                        mu.addCourse(addCourse.getCourseNameTXT(), addCourse.getCourseDescriptionTXT(), addCourse.getCourseSemestersValue());
                        JOptionPane.showMessageDialog((Component) null, "Course has been successfully created.", "Info.", 1);
                        addCourse.clearTXTS();
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        manageCourses.getDisplayCourseDetailsButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manageCourseOption = "display";

                try {
                    List<course> courses = mu.loadCourses();
                    if (courses.size() > 0) {
                        JList list = displayCourses.getCoursesList();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        for (course course : courses) {
                            newListModel.addElement(course.getCourseName());
                        }
                        list.setModel(newListModel);
                        handleCourseListSelection(list, courses);
                        displayCourses.getViewCourseButton().setText("View Course");
                        frame.setVisible(false);
                        frame.setContentPane(displayCourses.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "There are no courses stored in the database.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        displayCourses.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayCourses.unselectCoursesList();
                frame.setVisible(false);
                frame.setContentPane(manageCourses.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        manageCourses.getUpdateCourseDetailsButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manageCourseOption = "edit";

                try {
                    List<course> courses = mu.loadCourses();
                    if (courses.size() > 0) {
                        JList list = displayCourses.getCoursesList();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        for (course course : courses) {
                            newListModel.addElement(course.getCourseName());
                        }
                        list.setModel(newListModel);
                        handleCourseListSelection(list, courses);
                        displayCourses.getViewCourseButton().setText("Edit Course");
                        frame.setVisible(false);
                        frame.setContentPane(displayCourses.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "There are no courses stored in the database.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        displayCourses.getViewCourseButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (!selectedCourseName.equals("")) {
                        List<course> courses = mu.loadCourses();
                        if (courses.size() > 0) {
                            course selectedCourse = null;
                            for (course course : courses) {
                                if (course.getCourseName().equals(selectedCourseName)) {
                                    selectedCourse = course;
                                }
                            }
                            if (selectedCourse != null) {
                                if (manageCourseOption.equals("display")) {
                                    displaySelectedCourse.getCourseCodeTXT().setText(selectedCourse.getCourseCode());
                                    displaySelectedCourse.getCourseNameTXT().setText(selectedCourse.getCourseName());
                                    displaySelectedCourse.getCourseDescriptionTXT().setText(selectedCourse.getDescription());
                                    displaySelectedCourse.getCourseSemestersTXT().setText(String.valueOf(selectedCourse.getSemesters()));
                                    List<module> modules = mu.loadModules();
                                    if (modules.size() > 0) {
                                        JList list = displaySelectedCourse.getModuleList();
                                        DefaultListModel<String> newListModel = new DefaultListModel();
                                        int selectedCourseCode = Integer.parseInt(selectedCourse.getCourseCode());
                                        for (module module : modules) {
                                            if (module.getCourseID() == selectedCourseCode) {
                                                newListModel.addElement(module.getModuleName());
                                            }
                                        }
                                        list.setModel(newListModel);
                                    }

                                    frame.setVisible(false);
                                    frame.setContentPane(displaySelectedCourse.getPanelMain());
                                    frame.pack();
                                    frame.setVisible(true);
                                }

                                if (manageCourseOption.equals("edit")) {
                                    editSelectedCourse.getCourseNameTXT().setText(selectedCourse.getCourseName());
                                    editSelectedCourse.getCourseDescriptionTXT().setText(selectedCourse.getDescription());
                                    editSelectedCourse.getCourseSemestersTXT().setValue(selectedCourse.getSemesters());
                                    frame.setVisible(false);
                                    frame.setContentPane(editSelectedCourse.getPanelMain());
                                    frame.pack();
                                    frame.setVisible(true);
                                }
                                if (manageCourseOption.equals("edit_lecturer")) {
                                    editSelectedCourse.getCourseNameTXT().setText(selectedCourse.getCourseName());
                                    editSelectedCourse.getCourseDescriptionTXT().setText(selectedCourse.getDescription());
                                    editSelectedCourse.getCourseSemestersTXT().setValue(selectedCourse.getSemesters());
                                    frame.setVisible(false);
                                    frame.setContentPane(editSelectedCourse.getPanelMain());
                                    frame.pack();
                                    frame.setVisible(true);
                                }
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "A course has not been selected.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        displaySelectedCourse.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                if (mu.getUserType().equals("Manager")){
                    frame.setContentPane(displayCourses.getPanelMain());
                } else {
                    frame.setContentPane(student.getPanelMain());
                }
                frame.pack();
                frame.setVisible(true);
            }
        });
        editSelectedCourse.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(displayCourses.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        editSelectedCourse.getUpdateButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    List<course> courses = mu.loadCourses();
                    if (courses.size() > 0) {
                        course selectedCourse = null;
                        for (course course : courses) {
                            if (course.getCourseName().equals(selectedCourseName)) {
                                selectedCourse = course;
                            }
                        }
                        mu.updateCourse(Integer.parseInt(selectedCourse.getCourseCode()), editSelectedCourse.getCourseNameString(), editSelectedCourse.getCourseDescriptionString(), editSelectedCourse.getCourseSemestersValue());
                        JOptionPane.showMessageDialog((Component) null, "The course: " + selectedCourse.getCourseName() + ", has been successfully updated.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        manager.getManageModulesButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manageModules.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        manageModules.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manager.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        manageModules.getCreateNewModuleButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(createModule.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        createModule.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                createModule.clearTXTS();
                frame.setVisible(false);
                frame.setContentPane(manageModules.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        createModule.getCreateModuleButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (createModule.getModuleNameString().equals("")) {
                        JOptionPane.showMessageDialog((Component) null, "Can not create module. Module name is blank.", "Info.", 1);
                    } else if (createModule.getCreditsString().equals("Select")) {
                        JOptionPane.showMessageDialog((Component) null, "Can not create module. Please select allocated credits for this module.", "Info.", 1);
                    } else {
                        mu.createModule(createModule.getModuleNameString(), createModule.getCreditsString());
                        JOptionPane.showMessageDialog((Component) null, "Module has successfully been created.", "Info.", 1);
                        createModule.clearTXTS();
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        manageModules.getDisplayModuleDetailsButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manageCourseOption = "display";

                try {
                    List<module> modules = mu.loadModules();
                    if (modules.size() > 0) {
                        JList list = displayModules.getModulesList();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        for (module module : modules) {
                            newListModel.addElement(module.getModuleName());
                        }
                        list.setModel(newListModel);
                        handleModuleListSelection(list, modules);
                        displayModules.getViewModuleButton().setText("View Module");
                        frame.setVisible(false);
                        frame.setContentPane(displayModules.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "There are no modules stored in the database.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        manageModules.getUpdateModuleDetailsButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manageCourseOption = "edit";

                try {
                    List<module> modules = mu.loadModules();
                    if (modules.size() > 0) {
                        JList list = displayModules.getModulesList();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        for (module module : modules) {
                            newListModel.addElement(module.getModuleName());
                        }
                        list.setModel(newListModel);
                        handleModuleListSelection(list, modules);
                        displayModules.getViewModuleButton().setText("Edit Module");
                        frame.setVisible(false);
                        frame.setContentPane(displayModules.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "There are no modules stored in the database.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        displayModules.getViewModuleButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if(!selectedModuleName.equals("")) {
                        List<module> modules = mu.loadModules();
                        if (modules.size() > 0) {
                            module selectedModule = null;
                            for (module module : modules) {
                                if (module.getModuleName().equals(selectedModuleName)) {
                                    selectedModule = module;
                                }
                            }
                            if (selectedModule != null) {
                                if (manageCourseOption.equals("display")) {
                                    displaySelectedModule.getCodeTXT().setText(String.valueOf(selectedModule.getModuleCode()));
                                    displaySelectedModule.getNameTXT().setText(selectedModule.getModuleName());
                                    displaySelectedModule.getCreditsTXT().setText(String.valueOf(selectedModule.getCredits()));
                                    frame.setVisible(false);
                                    frame.setContentPane(displaySelectedModule.getPanelMain());
                                    frame.pack();
                                    frame.setVisible(true);
                                }
                                if (manageCourseOption.equals("edit")) {
                                    editSelectedModule.getNameTXTField().setText(selectedModule.getModuleName());
                                    if(selectedModule.getCredits() == 10){
                                        editSelectedModule.getCreditsTXTField().setSelectedIndex(1);
                                    }
                                    else{
                                        editSelectedModule.getCreditsTXTField().setSelectedIndex(2);
                                    }
                                    editSelectedModule.getCodeTXTField().setText(String.valueOf(selectedModule.getModuleCode()));
                                    frame.setVisible(false);
                                    frame.setContentPane(editSelectedModule.getPanelMain());
                                    frame.pack();
                                    frame.setVisible(true);
                                }
                                if (manageCourseOption.equals("edit_lecturer")) {
                                    editSelectedModule.getNameTXTField().setText(selectedModule.getModuleName());
                                    if(selectedModule.getCredits() == 10){
                                        editSelectedModule.getCreditsTXTField().setSelectedIndex(1);
                                    }
                                    else{
                                        editSelectedModule.getCreditsTXTField().setSelectedIndex(2);
                                    }
                                    editSelectedModule.getCodeTXTField().setText(String.valueOf(selectedModule.getModuleCode()));
                                    frame.setVisible(false);
                                    frame.setContentPane(editSelectedModule.getPanelMain());
                                    frame.pack();
                                    frame.setVisible(true);
                                }
                                if (manageCourseOption.equals("view_students")) {
                                    displayStudents.getModuleSubHeader().setText(selectedModule.getModuleCode()+", "+selectedModule.getModuleName());
                                    List<student> students = mu.loadStudents();
                                    List<user> users = mu.loadUsers();
                                    List<course> courses = mu.loadCourses();
                                    course moduleCourse = null;
                                    for (course course: courses){
                                        if(Integer.parseInt(course.getCourseCode()) == selectedModule.getCourseID()){
                                            moduleCourse = course;
                                        }
                                    }
                                    if(moduleCourse != null){
                                        JList list = displayStudents.getStudentsList();
                                        DefaultListModel<String> newListModel = new DefaultListModel();
                                        boolean studentsAttendingModule = false;
                                        for (student student : students) {
                                            if(Integer.parseInt(moduleCourse.getCourseCode()) == student.getCourseID()) {
                                                for(user user: users) {
                                                    if(Integer.parseInt(user.getUserID()) == student.getStudentID()) {
                                                        newListModel.addElement(String.valueOf(student.getStudentID())+", "+user.getfName()+" "+user.getsName());
                                                        studentsAttendingModule = true;
                                                    }
                                                }
                                            }
                                        }
                                        list.setModel(newListModel);
                                        selectedUserID = 0;
                                        handleUserListSelection(list, users);

                                        if(studentsAttendingModule) {
                                            frame.setVisible(false);
                                            frame.setContentPane(displayStudents.getPanelMain());
                                            frame.pack();
                                            frame.setVisible(true);
                                        }
                                        else{
                                            JOptionPane.showMessageDialog((Component) null, "There are no students attending this module.", "Info.", 1);
                                        }
                                    }
                                }
                                if(manageCourseOption.equals("upload_module")){
                                    JPanel panel = new JPanel();
                                    JLabel uploadLabel = new JLabel("Upload a file:");
                                    JFileChooser fileUploader = new JFileChooser();

                                    FileNameExtensionFilter filter = new FileNameExtensionFilter("File types: txt, pdf, csv, docx", "txt", "pdf","csv","docx");
                                    fileUploader.setFileFilter(filter);
                                    String userHome = System.getProperty("user.home");
                                    String desktopPath = userHome + File.separator + "Desktop";
                                    File desktopFolder = new File(desktopPath);
                                    if (desktopFolder.exists() && desktopFolder.isDirectory()) {
                                        fileUploader.setCurrentDirectory(desktopFolder);
                                    }
                                    fileUploader.setCurrentDirectory(desktopFolder);
                                    panel.add(uploadLabel);
                                    panel.add(fileUploader);

                                    int result = JOptionPane.showConfirmDialog((Component) null, panel, "File Uploader", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                                    if (result == 0){
                                        File selectedFile = fileUploader.getSelectedFile();
                                        String selectedFilePath = selectedFile.getPath();
                                        System.out.println(selectedFilePath);
                                        String[] splitPath = selectedFilePath.split("\\.");
                                        System.out.println(splitPath[1]);
                                        if(selectedFile != null) {
                                            modules = mu.loadModules();
                                            int selectedModuleCode = 0;
                                            for (module module : modules) {
                                                if (module.getModuleName().equals(selectedModuleName)) {
                                                    selectedModuleCode = module.getModuleCode();
                                                }
                                            }
                                            FileInputStream attr = new FileInputStream(selectedFile);
                                            if (mu.uploadFile(attr, selectedModuleCode, splitPath[1])) {
                                                JOptionPane.showMessageDialog((Component) null, "File uploaded successfully.", "Info.", 1);
                                            } else {
                                                JOptionPane.showMessageDialog((Component) null, "File could not be uploaded.", "Info.", 1);
                                            }
                                        }
                                    }
                                }
                                if(manageCourseOption.equals("download")){
                                    if (mu.downloadFile(selectedModule.getModuleCode()) == null){
                                        JOptionPane.showMessageDialog((Component) null, "File could not be downloaded.", "Info.", 1);
                                    } else {
                                        String userHome = System.getProperty("user.home");
                                        String downloadDirectory = userHome + File.separator + "Downloads";
                                        String desktopPath = userHome + File.separator + "Desktop";
                                        File desktopFolder = new File(desktopPath);
                                        ResultSet rs = mu.downloadFile(selectedModule.getModuleCode());
                                        Blob blob = rs.getBlob("note");
                                        if (blob.length() == 0){
                                            JOptionPane.showMessageDialog((Component) null, "This module has no files to download.", "Info.", 1);
                                            return;
                                        }
                                        String fileType = rs.getString("fType");
                                        InputStream in = blob.getBinaryStream();
                                        OutputStream out = new FileOutputStream(desktopPath+File.separator+selectedModuleName+"_notes."+fileType);
                                        byte[] buff = new byte[4096];
                                        int len = 0;
                                        while ((len = in.read(buff)) != -1) {
                                            out.write(buff, 0, len);
                                        }
                                        JOptionPane.showMessageDialog((Component) null, "Lecture notes downloaded.", "Info.", 1);
                                    }
                                }
                                if (manageCourseOption.equals("assign")) {
                                    assignSelectedModule.getCodeTXTField().setText(String.valueOf(selectedModule.getModuleCode()));
                                    assignSelectedModule.getNameTXT().setText(selectedModule.getModuleName());
                                    assignSelectedModule.getCreditsTXT().setText(String.valueOf(selectedModule.getCredits()));
                                    List<course> courses = mu.loadCourses();
                                    if(courses.size() > 0) {
                                        JList list = assignSelectedModule.getCoursesList();
                                        DefaultListModel<String> newListModel = new DefaultListModel<>();
                                        for (course course : courses) {
                                            newListModel.addElement(course.getCourseName());
                                        }
                                        list.setModel(newListModel);
                                        selectedCourseName = "";
                                        handleCourseListSelection(list, courses);
                                        editSelectedModule.getCodeTXTField().setText(String.valueOf(selectedModule.getModuleCode()));
                                        assignSelectedModule.getListTitle().setText("Courses");
                                        frame.setVisible(false);
                                        frame.setContentPane(assignSelectedModule.getPanelMain());
                                        frame.pack();
                                        frame.setVisible(true);
                                    }
                                    else{
                                        JOptionPane.showMessageDialog(null, "There are no courses stored in the database.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                }
                                if (manageCourseOption.equals("teacher")) {
                                    assignSelectedModule.getCodeTXTField().setText(String.valueOf(selectedModule.getModuleCode()));
                                    assignSelectedModule.getNameTXT().setText(selectedModule.getModuleName());
                                    assignSelectedModule.getCreditsTXT().setText(String.valueOf(selectedModule.getCredits()));
                                    List<user> lecturers = mu.loadUsers();
                                    if(lecturers.size() > 0) {
                                        JList list = assignSelectedModule.getCoursesList();
                                        DefaultListModel<String> newListModel = new DefaultListModel<>();
                                        for (user user : lecturers) {
                                            if(user.getUserType().equals("Lecturer")) {
                                                newListModel.addElement(user.getUserID() + ", " + user.getfName() + ", " + user.getsName());
                                            }
                                        }
                                        list.setModel(newListModel);
                                        selectedUserID = 0;
                                        handleUserListSelection(list, lecturers);
                                        editSelectedModule.getCodeTXTField().setText(String.valueOf(selectedModule.getModuleCode()));
                                        assignSelectedModule.getListTitle().setText("Teachers");
                                        frame.setVisible(false);
                                        frame.setContentPane(assignSelectedModule.getPanelMain());
                                        frame.pack();
                                        frame.setVisible(true);
                                    }
                                    else{
                                        JOptionPane.showMessageDialog(null, "There are no lecturers stored in the database.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                }
                            }
                        }
                    }
                    else{
                        JOptionPane.showMessageDialog(null, "A module has not been selected.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                } catch (FileNotFoundException ex) {
                    throw new RuntimeException(ex);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        editSelectedModule.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(displayModules.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        displaySelectedModule.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(displayModules.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        displayModules.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if(manageCourseOption.equals("download")){
                    displayModules.unselectModulesList();
                    frame.setVisible(false);
                    frame.setContentPane(student.getPanelMain());
                    frame.pack();
                    frame.setVisible(true);
                }
                else if (manageCourseOption.equals("teacher")) {
                    displayModules.unselectModulesList();
                    frame.setVisible(false);
                    frame.setContentPane(manageUsers.getPanelMain());
                    frame.pack();
                    frame.setVisible(true);
                } else if (manageCourseOption.equals("edit_lecturer") || manageCourseOption.equals("view_students") || manageCourseOption.equals("upload_module")) {
                    displayModules.unselectModulesList();
                    frame.setVisible(false);
                    frame.setContentPane(lecturer.getPanelMain());
                    frame.pack();
                    frame.setVisible(true);
                }
                else {
                    displayModules.unselectModulesList();
                    frame.setVisible(false);
                    frame.setContentPane(manageModules.getPanelMain());
                    frame.pack();
                    frame.setVisible(true);
                }

            }
        });
        editSelectedModule.getUpdateModuleButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (editSelectedModule.getCreditsTXT().equals("Select")) {
                    JOptionPane.showMessageDialog((Component) null, "Please assign module credits.", "Info.", 1);
                } else if (editSelectedModule.getNameTXT().equals("")) {
                    JOptionPane.showMessageDialog((Component) null, "A name is required for the module.", "Info.", 1);
                }
                    try {
                        mu.updateModule(editSelectedModule.getNameTXT(), Integer.parseInt(editSelectedModule.getCreditsTXT()), Integer.parseInt(editSelectedModule.getCodeTXT()));
                        JOptionPane.showMessageDialog((Component) null, "Module successfully updated.", "Info.", 1);
                    } catch (SQLException ex) {
                        throw new RuntimeException(ex);
                    }
                }
        });
        manageModules.getAssignModuleToCourseButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                manageCourseOption = "assign";
                try {
                    List<module> modules = mu.loadModules();
                    int unAssignedModules = 0;
                    if(modules.size() > 0){
                        JList list = displayModules.getModulesList();
                        DefaultListModel<String> newListModel = new DefaultListModel<>();
                        for (module module : modules) {
                            if (!(module.getCourseID() > 0)) {
                                newListModel.addElement(module.getModuleName());
                                unAssignedModules++;
                            }
                        }
                        if (unAssignedModules == 0){
                            JOptionPane.showMessageDialog(null, "There are no modules waiting to be assigned.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        }
                        list.setModel(newListModel);
                        handleModuleListSelection(list, modules);
                        displayModules.getViewModuleButton().setText("Assign Module");
                        frame.setVisible(false);
                        frame.setContentPane(displayModules.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    }
                    else{
                        JOptionPane.showMessageDialog(null, "There are no modules stored in the database.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        assignSelectedModule.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(displayModules.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        assignSelectedModule.getAssignModuleButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!(selectedCourseName.equals(""))) {
                    try {
                        if(manageCourseOption.equals("assign")) {
                            List<course> courses = mu.loadCourses();
                            int selectedCourseID = 0;
                            if (courses.size() > 0) {
                                for (course course : courses) {
                                    if (course.getCourseName().equals(selectedCourseName)) {
                                        selectedCourseID = Integer.parseInt(course.getCourseCode());
                                    }
                                }
                                mu.assignModule(Integer.parseInt(assignSelectedModule.getCodeTXT()), selectedCourseID);
                                JOptionPane.showMessageDialog(null, "Module successfully assigned to: " + selectedCourseName, "Info.", JOptionPane.INFORMATION_MESSAGE);
                                List<module> modules = mu.loadModules();
                                int unAssignedModules = 0;
                                JList list = displayModules.getModulesList();
                                DefaultListModel<String> newListModel = new DefaultListModel<>();
                                for (module module : modules) {
                                    if (!(module.getCourseID() > 0)) {
                                        unAssignedModules++;
                                        newListModel.addElement(module.getModuleName());
                                    }
                                }
                                if (unAssignedModules == 0) {
                                    JOptionPane.showMessageDialog(null, "There are no modules waiting to be assigned.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                                    frame.setVisible(false);
                                    frame.setContentPane(manageModules.getPanelMain());
                                } else {
                                    frame.setVisible(false);
                                    frame.setContentPane(displayModules.getPanelMain());
                                }
                                frame.pack();
                                frame.setVisible(true);
                                list.setModel(newListModel);
                                handleModuleListSelection(list, modules);
                                displayModules.getViewModuleButton().setText("Assign Module");
                            }
                        }

                    } catch (SQLException ex) {
                        throw new RuntimeException(ex);
                    }
            } else if (manageCourseOption.equals("teacher")) {
                    try {
                        List<user> teachers = mu.loadUsers();
                        user selectedTeacher = null;
                        if (teachers.size() > 0) {
                            for (user user : teachers) {
                                if (Integer.parseInt(user.getUserID()) == selectedUserID) {
                                    selectedTeacher = user;
                                }
                            }
                            if (selectedTeacher == null) {
                                JOptionPane.showMessageDialog((Component) null, "Please select a teacher to assign to this module.", "Info.", 1);
                                return;
                            }

                            mu.assignTeacher(Integer.parseInt(assignSelectedModule.getCodeTXT()), selectedUserID);
                            JOptionPane.showMessageDialog((Component) null, "Module successfully assigned to: " + selectedTeacher.getfName() + " " + selectedTeacher.getsName(), "Info.", 1);
                            List<module> modules = mu.loadModules();
                            //List<modulesAssignedTeachers> assignedModules = mu.loadModulesAssigned();
                            JList list = displayModules.getModulesList();
                            DefaultListModel<String> newListModel = new DefaultListModel();
                            int countUnassignedModules = modules.size();

                            for(module module: modules){
                                if(module.getStaffID() == 0){
                                    newListModel.addElement(module.getModuleName());
                                    countUnassignedModules--;
                                }

                            }

                            if (countUnassignedModules == modules.size()) {
                                JOptionPane.showMessageDialog((Component) null, "There are no modules waiting to be assigned.", "Info.", 1);
                                frame.setVisible(false);
                                frame.setContentPane(manageUsers.getPanelMain());
                            } else {
                                frame.setVisible(false);
                                frame.setContentPane(displayModules.getPanelMain());
                            }

                            frame.pack();
                            frame.setVisible(true);
                            list.setModel(newListModel);
                            handleModuleListSelection(list, modules);
                            displayModules.getViewModuleButton().setText("Assign Teacher");
                        }
                    } catch (SQLException ex) {
                        throw new RuntimeException(ex);
                    }
                } else {
                    JOptionPane.showMessageDialog((Component) null, "Course not selected to assign this module.", "Info.", 1);
                }

            }
        });
        manageUsers.getResetUserPasswordsButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    usersList = mu.loadUsers();
                    if (usersList.size() > 0) {
                        JList list = resetUserPassword.getResetUsersList();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        for (user user : usersList) {
                            newListModel.addElement(user.getUserID() + ", " + user.getfName() + ", " + user.getsName() + ", " + user.getUserType());
                        }
                        list.setModel(newListModel);
                        selectedUserID = 0;
                        handleUserListSelection(list, usersList);
                        frame.setVisible(false);
                        frame.setContentPane(resetUserPassword.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "No users with deactivated accounts.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        resetUserPassword.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manageUsers.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        resetUserPassword.getResetPasswordButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (selectedUserID != 0) {
                        List<user> users = mu.loadUsers();
                        user selectedUser = null;
                        for(user user: users){
                            if(Integer.parseInt(user.getUserID()) == selectedUserID){
                                selectedUser = user;
                            }
                        }


                        String newPassword = JOptionPane.showInputDialog((Component) null, "Enter a new password for user " + selectedUser.getsName() + " " + selectedUser.getfName(), "Reset Password", -1);
                        if (newPassword == null) {
                            return;
                        }

                        mu.updatePassword(selectedUserID, newPassword, newPassword);
                        JOptionPane.showMessageDialog((Component) null, "Users' password has successfully been updated.", "Info.", 1);
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "User account not selected.", "Info.", 1);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

                selectedUserID = 0;
            }
        });
        manageUsers.getAssignModuleButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manageCourseOption = "teacher";
                try {
                    List<module> modules = mu.loadModules();
                    //List<modulesAssignedTeachers> assignedModules = mu.loadModulesAssigned();
                    if (modules.size() > 0) {
                        JList list = displayModules.getModulesList();
                        DefaultListModel<String> newListModel = new DefaultListModel();

                        for (module module : modules) {
                            if (module.getStaffID() == 0) {
                                newListModel.addElement(module.getModuleName());
                            }
                        }
                        list.setModel(newListModel);
                        handleModuleListSelection(list, modules);
                        displayModules.getViewModuleButton().setText("Assign Teacher");
                        frame.setVisible(false);
                        frame.setContentPane(displayModules.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "There are no modules needing a teacher.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        manageUsers.getEnrolStudentButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    manageCourseOption = "enrol";
                    List<user> users = mu.loadUsers();
                    mu.getValidUser();
                    List<student> students = mu.loadStudents();
                    int countNotEnrolled = 0;
                    if (users.size() > 0) {
                        JList list = displayUsers.getStudentsList();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        for (user user : users) {
                            boolean assigned = false;
                            for (student student : students) {
                                if (user.getUserType().equals("Student") && student.getStudentID() == Integer.parseInt(user.getUserID())) {
                                    assigned = true;
                                    break;
                                }
                            }

                            if (!assigned && user.getUserType().equals("Student")) {
                                String ex001 = user.getUserID();
                                newListModel.addElement(ex001 + ", " + user.getfName() + user.getsName());
                                ++countNotEnrolled;
                            }
                        }

                        list.setModel(newListModel);
                        handleUserListSelection(list, users);
                        if (countNotEnrolled != 0) {
                            displayUsers.getEnrolStudentButton().setText("Enrol Student");
                            frame.setVisible(false);
                            frame.setContentPane(displayUsers.getPanelMain());
                            frame.pack();
                            frame.setVisible(true);
                        } else {
                            JOptionPane.showMessageDialog((Component) null, "There are no students needing to be enrolled.", "Info.", 1);
                        }
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "There are no modules needing a teacher.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        displayUsers.getBackButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(manageUsers.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });
        displayUsers.getEnrolStudentButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String ex001;
                    if (displayUsers.getEnrolStudentButton().getText().equals("Award Student")) {
                        if (selectedUserID != 0) {
                            String[] choices = new String[]{"Award", "Resit", "Withdraw"};
                            JPanel panel = new JPanel();
                            JLabel label = new JLabel("Select an award:");
                            JComboBox<String> comboBox = new JComboBox(choices);
                            panel.add(label);
                            panel.add(comboBox);
                            int result = JOptionPane.showConfirmDialog((Component) null, panel, "Award selection", 2, -1);
                            if (result == 0) {
                                int selectedOption = comboBox.getSelectedIndex();

                                List<course> courses = mu.loadCourses();
                                List<student> students = mu.loadStudents();
                                List<user> users = mu.loadUsers();
                                course selectedCourse = null;
                                student selectedStudent = null;
                                for(student student: students){
                                    if(student.getStudentID() == selectedUserID){
                                            selectedStudent = student;
                                    }
                                }


                                if(selectedStudent != null){
                                    for(course course: courses){
                                        if(Integer.parseInt(course.getCourseCode()) == selectedStudent.getCourseID()){
                                            selectedCourse = course;
                                        }
                                    }
                                }
                                if(selectedCourse != null) {
                                    List<module> modules = mu.loadModules();
                                    double totalNumberOfModules = 0;
                                    int totalMark = 0;
                                    int selectedCourseCode = Integer.parseInt(selectedCourse.getCourseCode());



                                    int labMark = 0;
                                    int examMark = 0;
                                    boolean canAward = true;
                                    Dictionary<String, List<Integer>>  marks= mu.loadStudentMarks(selectedStudent);
                                    for (module module : modules) {
                                        if (module.getCourseID() == selectedCourseCode) {
                                            List<Integer> moduleMark = marks.get(String.valueOf(module.getModuleCode()));
                                            if (moduleMark.get(0) == 0){
                                                labMark = 0;
                                            } else {
                                                labMark = Integer.parseInt(String.valueOf(moduleMark.get(0)));
                                            }
                                            if (moduleMark.get(1) == 0){
                                                examMark = 0;
                                            } else {
                                                examMark = Integer.parseInt(String.valueOf(moduleMark.get(1)));
                                            }
                                            totalMark =  labMark + examMark;
                                            if(totalMark < 50){
                                                canAward = false;
                                            }
                                        }
                                    }

                                    if (selectedOption == 0 && !canAward) {
                                        JOptionPane.showMessageDialog((Component) null, "The user has received a mark of less than 50 in at least one of their modules so they can not be awarded an Award.", "Info.", 1);
                                        return;
                                    }


                                    if (selectedUserID == 0) {
                                        JOptionPane.showMessageDialog((Component) null, "A student must be selected to receive an award.", "Info.", 1);
                                        return;
                                    }

                                    mu.issueAward(selectedUserID, selectedOption);
                                    JOptionPane.showMessageDialog((Component) null, "Student has been awarded: " + comboBox.getSelectedItem().toString() + ".", "Info.", 1);

                                    int countNotAwarded = 0;
                                    if (students.size() > 0) {
                                        JList list = displayUsers.getStudentsList();
                                        DefaultListModel<String> newListModel = new DefaultListModel<>();

                                        for (user user : users) {
                                            for (student student : students) {
                                                if (Integer.parseInt(user.getUserID()) == student.getStudentID()) {
                                                    if (student.getAward() == null) {
                                                        newListModel.addElement(user.getUserID() + ", " + user.getfName() + user.getsName());
                                                        countNotAwarded++;
                                                    }
                                                }
                                            }

                                        }
                                        list.setModel(newListModel);
                                        selectedUserID = 0;
                                        handleUserListSelection(list, users);
                                        if (countNotAwarded != 0) {
                                            displayUsers.getEnrolStudentButton().setText("Award Student");
                                            frame.setVisible(false);
                                            frame.setContentPane(displayUsers.getPanelMain());
                                            frame.pack();
                                            frame.setVisible(true);
                                        } else {
                                            JOptionPane.showMessageDialog((Component) null, "There are no students waiting to be issued an award.", "Info.", 1);
                                            frame.setVisible(false);
                                            frame.setContentPane(manageUsers.getPanelMain());
                                            frame.pack();
                                            frame.setVisible(true);
                                        }
                                    }
                                }
                            } else {
                                JOptionPane.showMessageDialog((Component) null, "There are no students waiting to be issued an award.", "Info.", 1);
                                frame.setVisible(false);
                                frame.setContentPane(manageUsers.getPanelMain());
                                frame.pack();
                                frame.setVisible(true);
                            }
                        } else {
                            JOptionPane.showMessageDialog((Component) null, "A student must be selected to be issued an award.", "Info.", 1);
                        }
                    } else {
                        List<course> courses = mu.loadCourses();
                        String[] choices = new String[courses.size()];
                        int counter = 0;

                        for (course course : courses) {
                            choices[counter] = course.getCourseCode() + ", " + course.getCourseName();
                            counter++;
                        }
                        JPanel panel = new JPanel();
                        JLabel label = new JLabel("Select a course:");
                        JComboBox<String> comboBoxx = new JComboBox(choices);
                        panel.add(label);
                        panel.add(comboBoxx);
                        int resultx = JOptionPane.showConfirmDialog((Component) null, panel, "Enrol a student", 2, -1);
                        if (resultx == 0) {
                            String selectedOptionx = (String) comboBoxx.getSelectedItem();
                            String[] parts = selectedOptionx.split(", ");
                            String firstPart = "";
                            String secondPart = "";
                            if (parts.length > 0) {
                                firstPart = parts[0].trim();
                                secondPart = parts[1].trim();
                            }

                            mu.enrolStudent(selectedUserID, Integer.parseInt(firstPart));

                            JOptionPane.showMessageDialog((Component) null, "Student has been enrolled in course: " + secondPart, "Info.", 1);
                            List<user> users = mu.loadUsers();
                            List<student> students = mu.loadStudents();
                            int countNotEnrolled = 0;
                            if (users.size() > 0) {
                                JList list = displayUsers.getStudentsList();
                                DefaultListModel<String> newListModel = new DefaultListModel();
                                for (user user : users) {
                                    boolean assigned = false;
                                    for (student student : students) {
                                        if (user.getUserType().equals("Student") && student.getStudentID() == Integer.parseInt(user.getUserID())) {
                                            assigned = true;
                                            break;
                                        }
                                    }

                                    if (!assigned && user.getUserType().equals("Student")) {
                                        ex001 = user.getUserID();
                                        newListModel.addElement(ex001 + ", " + user.getfName() + user.getsName());
                                        ++countNotEnrolled;
                                    }
                                }

                                list.setModel(newListModel);
                                handleUserListSelection(list, users);
                                if (countNotEnrolled == 0) {
                                    JOptionPane.showMessageDialog((Component) null, "No students waiting to be assigned to course.", "Info.", 1);
                                    frame.setVisible(false);
                                    frame.setContentPane(manageUsers.getPanelMain());
                                    frame.pack();
                                    frame.setVisible(true);
                                }
                            }
                        }
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        manageUsers.getIssueStudentAwardButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    List<user> users = mu.loadUsers();
                    List<student> students = mu.loadStudents();
                    int countNotAwarded = 0;
                    if (students.size() > 0) {
                        JList list = displayUsers.getStudentsList();
                        DefaultListModel<String> newListModel = new DefaultListModel();

                        for (user user: users){
                            for(student student: students) {
                                if (Integer.parseInt(user.getUserID()) == student.getStudentID()) {
                                    if(student.getAward() == null){
                                        newListModel.addElement(user.getUserID() + ", " + user.getfName() +" "+ user.getsName());
                                        countNotAwarded++;
                                    }
                                }
                            }
                        }
                        list.setModel(newListModel);
                        selectedUserID = 0;
                        handleUserListSelection(list, users);
                        if (countNotAwarded != 0) {
                            displayUsers.getEnrolStudentButton().setText("Award Student");
                            frame.setVisible(false);
                            frame.setContentPane(displayUsers.getPanelMain());
                            frame.pack();
                            frame.setVisible(true);
                        } else {
                            JOptionPane.showMessageDialog((Component) null, "There are no students waiting to be issued an award.", "Info.", 1);
                        }
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "There are no students waiting to be issued an award.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
        student.getViewCourseButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    if (mu.setStudent()) {

                        List<course> courses = mu.loadCourses();
                        if (courses.size() > 0) {
                            course selectedCourse = null;
                            for (course course : courses) {
                                if (course.getCourseCode().equals(mu.getCourseID())) {
                                    selectedCourse = course;
                                }
                            }
                            if (selectedCourse != null) {
                                displaySelectedCourse.getCourseCodeTXT().setText(selectedCourse.getCourseCode());
                                displaySelectedCourse.getCourseNameTXT().setText(selectedCourse.getCourseName());
                                displaySelectedCourse.getCourseDescriptionTXT().setText(selectedCourse.getDescription());
                                displaySelectedCourse.getCourseSemestersTXT().setText(String.valueOf(selectedCourse.getSemesters()));
                                List<module> modules = mu.loadModules();
                                if (modules.size() > 0) {
                                    JList list = displaySelectedCourse.getModuleList();
                                    DefaultListModel<String> newListModel = new DefaultListModel();
                                    int selectedCourseCode = Integer.parseInt(selectedCourse.getCourseCode());
                                    int labMark = 0;
                                    int examMark = 0;
                                    Dictionary<String, List<Integer>> marks = mu.getMarks();
                                    for (module module : modules) {
                                        if (module.getCourseID() == selectedCourseCode) {
                                            List<Integer> moduleMark = marks.get(String.valueOf(module.getModuleCode()));
                                            if (moduleMark.get(0) == 0) {
                                                labMark = 0;
                                            } else {
                                                labMark = Integer.parseInt(String.valueOf(moduleMark.get(0)));
                                            }
                                            if (moduleMark.get(1) == 0) {
                                                examMark = 0;
                                            } else {
                                                examMark = Integer.parseInt(String.valueOf(moduleMark.get(1)));
                                            }
                                            int totalMark = labMark + examMark;
                                            newListModel.addElement(module.getModuleName() + ", Total Marks= " + totalMark);
                                        }
                                    }
                                    list.setModel(newListModel);
                                }

                                frame.setVisible(false);
                                frame.setContentPane(displaySelectedCourse.getPanelMain());
                                frame.pack();
                                frame.setVisible(true);
                            } else {
                                JOptionPane.showMessageDialog((Component) null, "Course not found.", "Info.", 1);
                            }
                        }
                    } else{
                            JOptionPane.showMessageDialog((Component) null, "You have not been enrolled in a course.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        student.getViewDecisionButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                try {
                    if (mu.setStudent()){
                        if (mu.getAward() == null) {
                            displayDecision.getDecisionTXT().setText("No decision has been made yet, check again later");
                        } else {
                            displayDecision.getDecisionTXT().setText(mu.getAward());
                        }
                        frame.setVisible(false);
                        frame.setContentPane(displayDecision.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    } else {
                            JOptionPane.showMessageDialog((Component) null, "You have not been enrolled in a course.", "Info.", 1);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        displayDecision.getBackButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(student.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });

        lecturer.getUpdateModuleInformationButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manageCourseOption = "edit_lecturer";
                try {
                    List<module> modules = mu.loadModules();
                    if (modules.size() > 0) {
                        JList list = displayModules.getModulesList();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        boolean haveModules = false;
                        for (module module : modules) {
                            if(module.getStaffID() == mu.getCurrentUser().getInt("userId")) {
                                newListModel.addElement(module.getModuleName());
                                haveModules = true;
                            }
                        }
                        list.setModel(newListModel);
                        handleModuleListSelection(list, modules);
                        if(haveModules) {
                            displayModules.getViewModuleButton().setText("Edit Module");
                            frame.setVisible(false);
                            frame.setContentPane(displayModules.getPanelMain());
                            frame.pack();
                            frame.setVisible(true);
                        }
                        else{
                            JOptionPane.showMessageDialog((Component) null, "You have no assigned modules.", "Info.", 1);
                        }
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "There are no modules stored in the database.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        lecturer.getDisplayEnrolledStudentsButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manageCourseOption = "view_students";
                try {
                    List<module> modules = mu.loadModules();
                    if (modules.size() > 0) {
                        JList list = displayModules.getModulesList();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        boolean haveModules = false;
                        for (module module : modules) {
                            if(module.getStaffID() == mu.getCurrentUser().getInt("userId")) {
                                newListModel.addElement(module.getModuleName());
                                haveModules = true;
                            }
                        }
                        list.setModel(newListModel);
                        handleModuleListSelection(list, modules);
                        if(haveModules) {
                            displayModules.getViewModuleButton().setText("View Students");
                            frame.setVisible(false);
                            frame.setContentPane(displayModules.getPanelMain());
                            frame.pack();
                            frame.setVisible(true);
                        }
                        else{
                            JOptionPane.showMessageDialog((Component) null, "You have no assigned modules.", "Info.", 1);
                        }
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "There are no modules stored in the database.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        displayStudents.getBackButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(displayModules.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });

        displayStudents.getUpdateExamRecordButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<student> students = null;
                try {
                    students = mu.loadStudents();
                    student selectedStudent = null;
                    for (student student : students) {
                        if (student.getStudentID() == selectedUserID) {
                            selectedStudent = student;
                        }
                    }
                    String[] parts = displayStudents.getModuleSubHeaderTXT().split(", ");
                    int moduleCode = 0;
                    if (parts.length > 0) {
                        moduleCode = Integer.parseInt(parts[0].trim());
                    }

                    JPanel panel = new JPanel();
                    JLabel labLabel = new JLabel("Select a lab mark:");
                    JLabel examLabel = new JLabel("Select an exam mark:");
                    JSpinner labSpinner = new JSpinner();
                    JSpinner.DefaultEditor editor = ( JSpinner.DefaultEditor ) labSpinner.getEditor();
                    editor.getTextField().setEditable(false);
                    JSpinner examSpinner = new JSpinner();
                    JSpinner.DefaultEditor editor2 = ( JSpinner.DefaultEditor ) examSpinner.getEditor();
                    editor2.getTextField().setEditable(false);


                    Dictionary<String, List<Integer>> marks = mu.loadStudentMarks(selectedStudent);
                    List<module> modules = mu.loadModules();
                    module selectedModule = null;
                    for (module module : modules) {
                        if (module.getModuleCode() == moduleCode){
                            selectedModule = module;
                        }
                    }

                    int labMark = 0;
                    int examMark = 0;
                    List<Integer> moduleMark = marks.get(String.valueOf(selectedModule.getModuleCode()));
                    if (moduleMark.get(0) == 0){
                        labMark = 0;
                    } else {
                        labMark = Integer.parseInt(String.valueOf(moduleMark.get(0)));
                    }
                    if (moduleMark.get(1) == 0){
                        examMark = 0;
                    } else {
                        examMark = Integer.parseInt(String.valueOf(moduleMark.get(1)));
                    }
                    editor.getTextField().setText(String.valueOf(labMark));
                    editor2.getTextField().setText(String.valueOf(examMark));
                    panel.add(labLabel);
                    panel.add(labSpinner);
                    panel.add(examLabel);
                    panel.add(examSpinner);
                    int result = JOptionPane.showConfirmDialog((Component) null, panel, "Update Marks", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
                    if(result == 0) {
                        String examMarkString = ((JSpinner.DefaultEditor) examSpinner.getEditor()).getTextField().getText();
                        String labMarkString = ((JSpinner.DefaultEditor) labSpinner.getEditor()).getTextField().getText();

                        List<Integer> newMark = new ArrayList<>();
                        newMark.add(Integer.valueOf(labMarkString));
                        newMark.add(Integer.valueOf(examMarkString));
                        marks.put(String.valueOf(selectedModule.getModuleCode()), newMark);
                        if(mu.updateMarks(marks, selectedStudent)){
                            JOptionPane.showMessageDialog((Component) null, "Marks updated successfully.", "Info.", 1);
                        }
                        else{
                            JOptionPane.showMessageDialog((Component) null, "Marks could not be updated.", "Info.", 1);
                        }
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        lecturer.getUploadOrUpdateModuleButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manageCourseOption = "upload_module";
                try {
                    List<module> modules = mu.loadModules();
                    if (modules.size() > 0) {
                        JList list = displayModules.getModulesList();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        boolean haveModules = false;
                        for (module module : modules) {
                            if(module.getStaffID() == mu.getCurrentUser().getInt("userId")) {
                                newListModel.addElement(module.getModuleName());
                                haveModules = true;
                            }
                        }
                        list.setModel(newListModel);
                        handleModuleListSelection(list, modules);
                        if(haveModules) {
                            displayModules.getViewModuleButton().setText("Edit or Upload Module Files");
                            frame.setVisible(false);
                            frame.setContentPane(displayModules.getPanelMain());
                            frame.pack();
                            frame.setVisible(true);
                        }
                        else{
                            JOptionPane.showMessageDialog((Component) null, "You have no assigned modules.", "Info.", 1);
                        }
                    } else {
                        JOptionPane.showMessageDialog((Component) null, "There are no modules stored in the database.", "Info.", 1);
                    }

                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        student.getDownloadModuleNotesButton().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                manageCourseOption = "download";
                try {
                    List<module> modules = mu.loadModules();
                    List<student> students = mu.loadStudents();
                    ResultSet loggedInUser =  mu.getCurrentUser();
                    int userID = loggedInUser.getInt("userId");
                    int courseCode = 0;
                    for (student student2: students){
                        if(student2.getStudentID() == userID){
                            courseCode = student2.getCourseID();
                        }
                    }
                    if(courseCode != 0) {
                        JList list = displayModules.getModulesList();
                        DefaultListModel<String> newListModel = new DefaultListModel();
                        for (module module : modules) {
                            if(module.getCourseID() == courseCode) {
                                newListModel.addElement(module.getModuleName());
                            }
                        }
                        list.setModel(newListModel);
                        handleModuleListSelection(list, modules);
                        displayModules.getViewModuleButton().setText("Download Module Files");
                        frame.setVisible(false);
                        frame.setContentPane(displayModules.getPanelMain());
                        frame.pack();
                        frame.setVisible(true);
                    }
                    else{
                        JOptionPane.showMessageDialog((Component) null, "You have no assigned modules.", "Info.", 1);
                    }
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });

        manager.getAddBusinessRuleButton().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                frame.setContentPane(buisnessRules.getPanelMain());
                frame.pack();
                frame.setVisible(true);
            }
        });


    }

    public static JFrame getFrame() {
        return frame;
    }

    private static void handleUserListSelection(final JList list, List<user> usersList) {
        list.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    String selectedUser = (String)list.getSelectedValue();
                    if (selectedUser != null) {
                        String[] parts = selectedUser.split(",");
                        if (parts.length > 0) {
                            selectedUserID = Integer.parseInt(parts[0].trim());
                        } else {
                            System.out.println("Invalid format for selected user.");
                        }
                    } else {
                        System.out.println("No user selected.");
                    }
                }

            }
        });
    }

    private static void handleCourseListSelection(final JList<String> list, List<course> courses) {
        list.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int selectedIndex = list.getSelectedIndex();
                    if (selectedIndex != -1) {
                        selectedCourseName = (String)list.getModel().getElementAt(selectedIndex);
                    } else {
                        System.out.println("No course selected.");
                    }
                }

            }
        });
    }

    private static void handleModuleListSelection(final JList<String> list, List<module> modules) {
        list.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    int selectedIndex = list.getSelectedIndex();
                    if (selectedIndex != -1) {
                        selectedModuleName = (String)list.getModel().getElementAt(selectedIndex);
                    } else {
                        System.out.println("No module selected.");
                    }
                }

            }
        });
    }
}
