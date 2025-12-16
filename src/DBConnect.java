import java.io.*;
import java.sql.*;
import java.util.Scanner;
import static java.lang.System.exit;
public class DBConnect {
    // Create the Singleton instance mysqlConn
    private static Connection mysqlConn = null;
    //this block will run only once when class is loaded into memory
    static
    {
        String url = "jdbc:mysql:// ";
        String dbName ="";
        String user = "" ;
        String password = "";
        try {
            Scanner sc = new Scanner(new File("src/dbConnect.txt"));
            if (sc.hasNextLine()) url = url + sc.nextLine()+"/";
            if (sc.hasNextLine()) dbName = sc.nextLine();
            if (sc.hasNextLine()) user = sc.nextLine();
            if (sc.hasNextLine()) password = sc.nextLine();
            sc.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            System.out.println("An error occurred while reading dbConnect.txt");
            exit(-1);
        }
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            mysqlConn = DriverManager.getConnection(url+dbName, user, password);
            System.out.print("MySQL DB Connection is successful");
        }
        catch (ClassNotFoundException | SQLException e) {
            try {
                url = "jdbc:mysql://localhost:3306/";
                mysqlConn = DriverManager.getConnection(url+dbName, user, password);
                System.out.print("MySQL DB Connection is successful");
            } catch (SQLException alternativeException) {
                System.out.print("User has not ssh'd");
                alternativeException.printStackTrace();
            }
        }
    }
    public static Connection getMysqlConnection()
    {return mysqlConn;}

    public static void main(String[] args){
        getMysqlConnection();
    }
}
