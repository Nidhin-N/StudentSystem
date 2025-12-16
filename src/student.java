import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class student  {

    int studentID;

    int courseID;

    String award;

    String marks;

    public student(int studentID, int courseID, String award, String marks) {
        this.studentID = studentID;
        this.courseID = courseID;
        this.award = award;
        this.marks = marks;
    }


    public int getCourseID() {
        return courseID;
    }

    public int getStudentID() {
        return studentID;
    }

    public String getAward() {
        return award;
    }
}
