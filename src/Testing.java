import java.io.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Dictionary;
import java.util.List;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.jupiter.api.*;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;




public class Testing {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void before() {
        System.setOut(new PrintStream(outContent));
    }

    @Test
    void DBConnect() {
        DBConnect DBConnect = new DBConnect();
        assertEquals("MySQL DB Connection is successful", outContent.toString());
    }

    @Nested
    class innerTest {
        public static ModelUser mu = new ModelUser();

        public void login() {
            try {
                mu.login("albin@gmail.com", "albin");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        @Test
        void createUser() {
            user user1 = new user("4", "Alan", "Francis", "28/12/2003", "Male", "alanmf2003@gmail.com", "Student", "null", "alan");
            assertEquals(user1.getUserID(), "4");
            assertEquals(user1.getfName(), "Alan");
            assertEquals(user1.getsName(), "Francis");
            assertEquals(user1.getDOB(), "28/12/2003");
            assertEquals(user1.getGender(), "Male");
            assertEquals(user1.getEmail(), "alanmf2003@gmail.com");
            assertEquals(user1.getUserType(), "Student");
            assertEquals(user1.getQualification(), "null");

        }

        @Test
        void loadMarksTest() throws SQLException {
            login();
            List<student> students = mu.loadStudents();
            student selectedStudent = null;
            for (student student: students){
                if (student.getStudentID() == 3){
                    selectedStudent = student;
                }
            }
            Dictionary<String, List<Integer>> mark = mu.loadStudentMarks(selectedStudent);
            assertEquals("{3=[22, 45], 2=[35, 30]}", mark.toString());
        }

        @Test
        public void testUpdatePassword() throws SQLException {
            login();
            int testUserID = 3;
            String testCurrentPassword = "albin";
            String testNewPassword = "alan";

            boolean result = mu.updatePassword(testUserID, testCurrentPassword, testNewPassword);

            assertTrue(result);
        }

        @Test
        void testLogin() throws SQLException {
            String testEmail = "albin@gmail.com";
            String testPassword = "error";

            boolean result = mu.login(testEmail, testPassword);

            assertFalse(result);
        }

        @After
        public void restoreStreams() {
            System.setOut(originalOut);
        }
    }
}
