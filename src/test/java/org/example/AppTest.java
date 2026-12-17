package org.example;

import com.toedter.calendar.JDateChooser;
import junit.framework.TestCase;
import javax.swing.*;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;

public class AppTest extends TestCase {
    private Connection connection;

    @Override
    protected void setUp() throws SQLException {
        // Each test gets a private in-memory database.
        connection = DriverManager.getConnection("jdbc:h2:mem:;MODE=MySQL");
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE signup (form_no VARCHAR(20) PRIMARY KEY, "
                    + "name VARCHAR(100), father_name VARCHAR(100), date_of_birth DATE, "
                    + "gender VARCHAR(20), email VARCHAR(255), marital_status VARCHAR(30), "
                    + "address VARCHAR(255), city VARCHAR(100), pin_code VARCHAR(10), state VARCHAR(100))");
        }
    }

    @Override
    protected void tearDown() throws SQLException {
        connection.close();
    }

    private int register(String name) throws SQLException {
        return SingUpOne.insertSignup(connection, "1234", name, "Peter",
                Date.valueOf("2000-02-29"), "Male", "anton@example.com", "Single",
                "Hauptstr. 1", "Dresden", "01067", "Sachsen");
    }

    public void testSignupSavesAllFields() throws SQLException {
        assertEquals(1, register("Anton"));
        try (Statement statement = connection.createStatement();
             ResultSet row = statement.executeQuery("SELECT * FROM signup")) {
            assertTrue(row.next());
            assertEquals("1234", row.getString("form_no"));
            assertEquals("Anton", row.getString("name"));
            assertEquals("Peter", row.getString("father_name"));
            assertEquals(Date.valueOf("2000-02-29"), row.getDate("date_of_birth"));
            assertEquals("Male", row.getString("gender"));
            assertEquals("anton@example.com", row.getString("email"));
            assertEquals("Single", row.getString("marital_status"));
            assertEquals("Hauptstr. 1", row.getString("address"));
            assertEquals("Dresden", row.getString("city"));
            assertEquals("01067", row.getString("pin_code"));
            assertEquals("Sachsen", row.getString("state"));
            assertFalse(row.next());
        }
    }

    public void testNameWithApostropheIsPreserved() throws SQLException {
        register("Антон O'Connor");
        try (Statement statement = connection.createStatement();
             ResultSet row = statement.executeQuery("SELECT name FROM signup")) {
            assertTrue(row.next());
            assertEquals("Антон O'Connor", row.getString("name"));
        }
    }

    public void testDuplicateFormNumberIsRejected() throws SQLException {
        register("Anton");
        try {
            register("Anna");
            fail("Expected a duplicate form number error");
        } catch (SQLIntegrityConstraintViolationException expected) {
            assertEquals("23505", expected.getSQLState());
        }
    }

    public void testClearFieldsResetsAllInputs() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            JTextField[] fields = new JTextField[7];
            for (int i = 0; i < fields.length; i++) {
                fields[i] = new JTextField("value " + i);
            }
            JDateChooser date = new JDateChooser();
            date.setDate(Date.valueOf("2000-02-29"));
            ButtonGroup gender = new ButtonGroup();
            gender.add(new JRadioButton("Male", true));
            ButtonGroup status = new ButtonGroup();
            status.add(new JRadioButton("Single", true));

            SingUpOne.clearFields(date, gender, status, fields);

            for (JTextField field : fields) {
                assertEquals("", field.getText());
            }
            assertNull(date.getDate());
            assertNull(gender.getSelection());
            assertNull(status.getSelection());
        });
    }
}
