import java.sql.Connection;
import java.sql.SQLException;

public class user {
    String userID; String fName; String sName; String DOB; String gender; String email; String userType; String qualification; String password;


    public user (String userID, String fName, String sName, String DOB, String gender, String email, String userType, String qualification, String password){
        this.userID = userID;
        this.fName = fName;
        this.sName = sName;
        this.DOB = DOB;
        this.gender = gender;
        this.email = email;
        this.userType = userType;
        this.qualification = qualification;
        this.password = password;
    }
    public String getUserID() {
        return userID;
    }

    public String getfName() {
        return fName;
    }

    public String getsName() {
        return sName;
    }

    public String getDOB() {
        return DOB;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public String getUserType() {
        return userType;
    }

    public String getQualification() {
        return qualification;
    }

    public String getPassword() {
        return password;
    }
}
