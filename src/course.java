import java.util.ArrayList;

public class course {

    String courseName;
    String courseCode;
    ArrayList<module> moduleList;
    ArrayList<student> enrolledStudents;
    String description;
    int semesters;

    public course(String cCode, String cName, String des, int semesters){
        this.courseCode = cCode;
        this.courseName = cName;
        this.description = des;
        this.semesters = semesters;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getDescription() {
        return description;
    }

    public void displayDetails(){
        System.out.println(semesters);
        for (module mod: moduleList){
            System.out.println(mod);
        }
    }

    public void updateInfo(String des){
        description = des;
        System.out.println("Description has been updated");
    }

    public int getSemesters() {
        return semesters;
    }
}


