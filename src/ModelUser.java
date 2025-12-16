import javax.swing.*;
import java.awt.desktop.SystemSleepEvent;
import java.io.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.sql.*;
import java.util.*;

public class ModelUser {
    private String email;
    private String password;
    private String fName;
    private String sName;
    private String gender;
    private String dob;

    private String courseID;
    private String userID;
    private String award;
    private static Dictionary<String, List<Integer>> marks = new Hashtable<>();
    private int validUser;

    private String userType;

    private ResultSet currentUser;

    // a reference to the singleton instance in MySQLConnect.java
    static Connection sqlConn = DBConnect.getMysqlConnection();


    // this method checks if provided credentials is found in table userTb
// it uses the sqlConn Singleton instance to run SQL SELECT query
    public boolean login(String email, String password) throws SQLException {
        String SqlQuery = "SELECT * From User WHERE email=? and password=?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setString(1, email);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        if (rs.next()){
            currentUser = rs;
            userType = rs.getString("userType");
            this.email = rs.getString("email");
            this.password = rs.getString("password");
            int v = rs.getInt("isApproved");
            if (v == 0){
                validUser = 0;
            }
            else{
                validUser = 1;
            }
            return true;
        }
        else return false;
    }

    public boolean setStudent() throws SQLException {
        String SqlQuery = "SELECT * FROM `User`,`Student` WHERE User.userId = (SELECT User.userId FROM `User` WHERE email=? AND password=? AND User.userId = Student.userId);";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setString(1, this.email);
        ps.setString(2, this.password);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            this.courseID = rs.getString("courseID");
            this.award = rs.getString("award");
            this.userID = rs.getString("userId");
            String value = rs.getString("marks");
            value = value.substring(1, value.length()-1);
            String[] keyvaluepairs = value.split("], ");
            for(String getValue: keyvaluepairs){
                String[] seperateByEquals = getValue.split("=");
                String moduleCode = seperateByEquals[0];
                String rest = seperateByEquals[1];
                rest = rest.replaceAll("]","");
                rest = rest.replaceAll("\\[", "");
                String[] getInts = rest.split(", ");
                List<Integer> modMark = new ArrayList<>();
                for(String currentInt: getInts){
                    modMark.add(Integer.valueOf(currentInt));
                }
                marks.put(moduleCode, modMark);
            }
            return true;
        } else {
            return false;
        }
    }

    public String getCourseID() {
        return this.courseID;
    }

    public Dictionary<String, List<Integer>> getMarks(){
        return this.marks;
    }

    public String getAward(){
        return this.award;
    }

    public boolean addUser(String fName, String sName, String dob, String gender, String email, String password, String userType, String qualification)
            throws SQLException {
        String SqlQuery ="Insert into User values(?,?,?,?,?,?,?,?,?,?,?);";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setString(1, null);
        ps.setString(2,fName);
        ps.setString(3,sName);
        ps.setString(4,dob);
        ps.setString(5,gender);
        ps.setString(6,email);
        ps.setString(7,password);
        ps.setString(8, userType);
        ps.setInt(9, 0);
        ps.setString(10, qualification);
        ps.setInt(11, 0);
        if (ps.executeUpdate() >0) return true; else return false;
    }

    public boolean updatePassword(int userID, String currentPass, String newPass)throws SQLException {
            List<user> users = loadUsers();
            user selectedUser = null;
            for(user user: users){
                if(user.getUserID().equals(currentUser.getString("userId"))){
                    selectedUser = user;
                }
            }
            if (currentUser.getString("userType").equals("Manager")) {
                String SqlQuery = "UPDATE User SET password =? WHERE userId =?;";
                PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
                ps.setString(1, newPass);
                ps.setInt(2, userID);
                ps.executeUpdate();
                return true;
            }
            if (selectedUser.getPassword().equals(currentPass)) {
                if (selectedUser.getPassword().equals(newPass)) {
                    JOptionPane.showMessageDialog(null, "New password can not be the same as current password.", "Info.", JOptionPane.INFORMATION_MESSAGE);
                    return false;
                }
                userID = currentUser.getInt("userId");
                System.out.println(userID);
                String SqlQuery = "UPDATE User SET password =? WHERE userId =?;";
                PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
                ps.setString(1, newPass);
                ps.setInt(2, userID);
                ps.executeUpdate();
                return true;
            }
            return false;
        }

    public List<user> loadUnapprovedUsers()throws SQLException {
        String SqlQuery = "SELECT * From User WHERE isApproved=?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1, 0);
        ResultSet rs = ps.executeQuery();
        List<user> users = new ArrayList<>();
        while (rs.next()) {
            String userID = new String(String.valueOf(rs.getInt("userId")));
            String fName = rs.getString("firstName");
            String sName = rs.getString("surname");
            String DOB = rs.getString("dob");
            String gender = rs.getString("gender");
            String email = rs.getString("email");
            String userType = rs.getString("userType");
            String qualification = rs.getString("qual");
            String password = rs.getString("password");
            user user = new user(userID, fName, sName, DOB, gender, email, userType, qualification, password);
            users.add(user);
        }
        return users;
    }

    public void approveUser(user user) throws SQLException {
        int userID = Integer.parseInt(user.getUserID());
        String SqlQuery = "UPDATE User SET isApproved =? WHERE userId =?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1, 1);
        ps.setInt(2, userID);
        ps.executeUpdate();
    }

    public void denyUser(user user) throws SQLException {
        int userID = Integer.parseInt(user.getUserID());
        String SqlQuery = "DELETE FROM User WHERE userId =?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1, userID);
        ps.executeUpdate();
    }

    public List<user> loadDeactivatedUsers()throws SQLException {
        String SqlQuery = "SELECT * From User WHERE accountActive=?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1, 0);
        ResultSet rs = ps.executeQuery();
        List<user> users = new ArrayList<>();
        while (rs.next()) {
            String userID = new String(String.valueOf(rs.getInt("userId")));
            String fName = rs.getString("firstName");
            String sName = rs.getString("surname");
            String DOB = rs.getString("dob");
            String gender = rs.getString("gender");
            String email = rs.getString("email");
            String userType = rs.getString("userType");
            String qualification = rs.getString("qual");
            String password = rs.getString("password");
            user user = new user(userID, fName, sName, DOB, gender, email, userType, qualification, password);
            users.add(user);
        }
        return users;
    }

    public void activateUserAccount(int userID) throws SQLException {
        String SqlQuery = "UPDATE User SET AccountActive =? WHERE userId =?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1, 1);
        ps.setInt(2, userID);
        ps.executeUpdate();
    }

    public List<user> loadActivatedUsers()throws SQLException {
        String SqlQuery = "SELECT * From User WHERE accountActive=?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1, 1);
        ResultSet rs = ps.executeQuery();
        List<user> users = new ArrayList<>();
        while (rs.next()) {
            String userID = new String(String.valueOf(rs.getInt("userId")));
            String fName = rs.getString("firstName");
            String sName = rs.getString("surname");
            String DOB = rs.getString("dob");
            String gender = rs.getString("gender");
            String email = rs.getString("email");
            String userType = rs.getString("userType");
            String qualification = rs.getString("qual");
            String password = rs.getString("password");

            user user = new user(userID, fName, sName, DOB, gender, email, userType, qualification, password);
            users.add(user);
        }
        return users;
    }

    public void deactivateUserAccount(int userID) throws SQLException {
        String SqlQuery = "UPDATE User SET AccountActive =? WHERE userId =?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1, 0);
        ps.setInt(2, userID);
        ps.executeUpdate();
    }



    public int getValidUser() {
        return validUser;
    }
    public String getUserType(){
        return this.userType;
    }

    public ResultSet getCurrentUser() {
        return currentUser;
    }


    public void addCourse(String courseNameTXT, String courseDescriptionTXT, int courseSemestersTXT) throws SQLException {
        String SqlQuery ="Insert into Course values(?,?,?,?);";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setString(1, null);
        ps.setString(2,courseNameTXT);
        ps.setString(3,courseDescriptionTXT);
        ps.setInt(4, courseSemestersTXT);
        ps.executeUpdate();
    }

    public List<course> loadCourses() throws SQLException {
        String SqlQuery = "SELECT * From Course;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ResultSet rs = ps.executeQuery();
        List<course> courses = new ArrayList<>();
        while (rs.next()) {
            String courseCode = new String(String.valueOf(rs.getInt("courseID")));
            String courseName = rs.getString("courseName");
            String courseDescription = rs.getString("description");
            int courseSemesters = rs.getInt("semesters");
            course course = new course(courseCode, courseName, courseDescription, courseSemesters);
            courses.add(course);
        }
        return courses;

    }

    public List<module> loadModules() throws SQLException {
        String SqlQuery = "SELECT * From Module;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ResultSet rs = ps.executeQuery();
        List<module> modules = new ArrayList<>();
        while (rs.next()) {
            int moduleCode = rs.getInt("code");
            String moduleName = rs.getString("moduleName");
            int moduleCredit = rs.getInt("credit");
            int courseCode = rs.getInt("courseID");
            int staffID = rs.getInt("userID");
            module module = new module(moduleCode, moduleName, moduleCredit, courseCode, staffID);
            modules.add(module);
        }
        return modules;

    }

    public void updateCourse(int courseCode, String courseNameTXT, String courseDescriptionTXT, int courseSemestersValue) throws SQLException {
        String SqlQuery = "UPDATE Course SET courseName=?, description=?, semesters=? WHERE courseID=?";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setString(1,courseNameTXT);
        ps.setString(2,courseDescriptionTXT);
        ps.setInt(3, courseSemestersValue);
        ps.setInt(4, courseCode);
        ps.executeUpdate();
    }

    public void createModule(String moduleNameString, String creditsString) throws SQLException {
        String SqlQuery ="Insert into Module values(?,?,?,?,?,?,?);";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setString(1, null);
        ps.setString(2,moduleNameString);
        ps.setString(3,creditsString);
        ps.setString(4, null);
        ps.setInt(5, 0);
        ps.setString(6, "");
        ps.setString(7, "");
        ps.executeUpdate();
    }

    public void updateModule(String moduleName, int moduleCredits, int moduleCode) throws SQLException {
        String SqlQuery = "UPDATE Module SET moduleName=?, credit=? WHERE code=?";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setString(1,moduleName);
        ps.setInt(2,moduleCredits);
        ps.setInt(3,moduleCode);
        ps.executeUpdate();
    }

    public void assignModule(int moduleCode, int selectedCourseID) throws SQLException {
        String SqlQuery = "UPDATE Module SET courseID=? WHERE code=?";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1,selectedCourseID);
        ps.setInt(2,moduleCode);
        ps.executeUpdate();
    }

    public List<user> loadUsers()throws SQLException {
        String SqlQuery = "SELECT * From User WHERE isApproved=? AND accountActive=?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1,1);
        ps.setInt(2,1);
        ResultSet rs = ps.executeQuery();
        List<user> users = new ArrayList<>();
        while (rs.next()) {
            String userID = new String(String.valueOf(rs.getInt("userId")));
            String fName = rs.getString("firstName");
            String sName = rs.getString("surname");
            String DOB = rs.getString("dob");
            String gender = rs.getString("gender");
            String email = rs.getString("email");
            String userType = rs.getString("userType");
            String qualification = rs.getString("qual");
            String password = rs.getString("password");
            user user = new user(userID, fName, sName, DOB, gender, email, userType, qualification, password);
            users.add(user);
        }
        return users;
    }

    public void assignTeacher(int codeID, int userID) throws SQLException {
        String SqlQuery = "UPDATE Module SET userID = ? WHERE code = ?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1,userID);
        ps.setInt(2,codeID);
        ps.executeUpdate();
    }

    public void enrolStudent(int selectedUserID, int selectedCourseID) throws SQLException {
        List<course> courses = loadCourses();
        List<module> modules = loadModules();
        Dictionary<String, String> mark = new Hashtable<>();
        for (course c : courses){
            if (Integer.parseInt(c.getCourseCode()) == selectedCourseID){
                for (module m : modules){
                    if (m.getCourseID() == (selectedCourseID)) {
                        mark.put(String.valueOf(m.getModuleCode()), "[0, 0]");
                    }
                }
            }
        }
        String SqlQuery = "INSERT INTO Student(userId, courseID, award, marks) VALUES (?,?,?,?);";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1,selectedUserID);
        ps.setInt(2,selectedCourseID);
        ps.setString(3, null);
        ps.setString(4, mark.toString());
        ps.executeUpdate();
    }

    public List<student> loadStudents()throws SQLException {
        String SqlQuery = "SELECT * From Student;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ResultSet rs = ps.executeQuery();
        List<student> students = new ArrayList<>();
        while (rs.next()) {
            int userID = rs.getInt("userId");
            int courseID = rs.getInt("courseID");
            String award = rs.getString("award");
            String marks = rs.getString("marks");
            student student = new student(userID, courseID, award, marks);
            students.add(student);
        }
        return students;
    }

    public void issueAward(int selectedUserID, int option) throws SQLException {
        String SqlQuery = "UPDATE Student SET award=? WHERE userId=?";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        if(option == 0){
            ps.setString(1,"Award");
        } else if (option == 1) {
            ps.setString(1,"Resit");
        }
        else{
            ps.setString(1,"Withdraw");
        }
        ps.setInt(2,selectedUserID);
        ps.executeUpdate();
    }

    public Dictionary<String, List<Integer>> loadStudentMarks(student selectedStudent) throws SQLException {
        Dictionary<String, List<Integer>> m = new Hashtable<>();
        String SqlQuery = "SELECT marks FROM `Student` WHERE userId =?;";
        PreparedStatement ps = sqlConn.prepareStatement(SqlQuery);
        ps.setInt(1, selectedStudent.getStudentID());
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            String value = rs.getString("marks");
            value = value.substring(1, value.length()-1);
            String[] keyvaluepairs = value.split("], ");
            for(String getValue: keyvaluepairs){
                String[] seperateByEquals = getValue.split("=");
                String moduleCode = seperateByEquals[0];
                String rest = seperateByEquals[1];
                rest = rest.replaceAll("]","");
                rest = rest.replaceAll("\\[", "");
                String[] getInts = rest.split(", ");
                List<Integer> modMark = new ArrayList<>();
                for(String currentInt: getInts){
                    modMark.add(Integer.valueOf(currentInt));
                }
                m.put(moduleCode, modMark);
            }
            return m;
        } else {
            return null;
        }
    }
    public boolean updateMarks(Dictionary<String, List<Integer>> marks, student selectedStudent) throws SQLException {
        String sqlQuery = "UPDATE `Student` SET marks=? WHERE userID=?;";
        PreparedStatement ps = sqlConn.prepareStatement(sqlQuery);
        ps.setString(1, marks.toString());
        ps.setInt(2, selectedStudent.getStudentID());
        if(ps.executeUpdate() == 1){
            return true;
        }
        return false;
    }

    public boolean uploadFile(FileInputStream meta, int moduleCode, String filetype) throws SQLException {
        String sqlQuery = "UPDATE `Module` SET note=?, fType=? WHERE code=?;";
        PreparedStatement ps = sqlConn.prepareStatement(sqlQuery);
        ps.setBlob(1, meta);
        ps.setString(2, filetype);
        ps.setInt(3, moduleCode);
        if(ps.executeUpdate()==1){
            return true;
        }
        return false;
    }

    public ResultSet downloadFile(int moduleCode) throws SQLException, IOException {
        String sqlQuery = "SELECT `note`,`fType` FROM `Module` WHERE code=?;";
        PreparedStatement ps = sqlConn.prepareStatement(sqlQuery);
        ps.setInt(1, moduleCode);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs;
        }
        return null;
    }
}