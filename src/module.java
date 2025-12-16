import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class module {
    String moduleName;
    int moduleCode;
    int credits;
    int courseID;

    int staffID;
    private List<student> students = new ArrayList<>();
    private String materialTitle;
    static Scanner userInput = new Scanner(System.in);


    public module (int moduleCode, String moduleName, int credits, int courseID, int staffID){
        this.moduleCode = moduleCode;
        this.moduleName = moduleName;
        this.credits = credits;
        this.courseID = courseID;
        this.staffID = staffID;
    }

    public int getCourseID() {
        return courseID;
    }

    public int getCredits() {
        return credits;
    }

    public int getModuleCode() {
        return moduleCode;
    }

    public String getModuleName() {
        return moduleName;
    }

    public int getStaffID() {
        return staffID;
    }

    public void displayEnrolledStudents(){
        /*for (student stu: students){
            System.out.println(stu.fName + stu.sName);
        }*/
    }

    /*public void updateMaterial(String title){
        this.materialTitle = title;
        doNotify();
    }

    public void doNotify(){
        for (student stu: students){
            stu.notifyMe(this.materialTitle);
        }
    }*/

    public void downloadMaterial(){
        System.out.println(this.materialTitle + " has been downloaded.");
    }

    /*public void updateInfo(){
        System.out.println("What module info would you like to update? \nType 'name' to update module name, 'code' to update module code or 'credits' to update module credits");
        String choice = userInput.nextLine();
        switch (choice){
            case "name":
                System.out.println("Enter new module name: ");
                String name = userInput.nextLine();
                this.moduleName = name;
            case "code":
                System.out.println("Enter new module code: ");
                String code = userInput.nextLine();
                this.moduleCode = code;
            case "credits":
                System.out.println("Enter new module credits: ");
                int c = userInput.nextInt();
                this.credits = c;
            default:
                System.out.println("Option does not exist!");
        }
    }*/

    public void displayInfo(){
        System.out.println(moduleName + moduleCode + credits);
    }

    public void assignCourse(ArrayList<course> courses, module m){
        System.out.println("Please type in the course code: ");
        String cCode = userInput.nextLine();
        for (course c: courses){
            if (c.courseCode.equals(cCode)){
                c.moduleList.add(m);
            }
        }
    }
}
