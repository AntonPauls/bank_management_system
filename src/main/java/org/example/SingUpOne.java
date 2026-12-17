package org.example;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;
import java.util.Random;
import java.awt.event.*;

public class SingUpOne extends JFrame implements ActionListener {
    private static final int TEXT_FIELD_WIDTH = 350;

    private final Random random = new Random();
    private int formNumber = 1000 + random.nextInt(9000);
    private final JLabel formHeading;

    private final JTextField nameTextField = new JTextField();
    private final JTextField fnameTextField = new JTextField();
    private final JTextField emailAddressTextField = new JTextField();
    private final JTextField addressTextField = new JTextField();
    private final JTextField cityTextField = new JTextField();
    private final JTextField pinCodeTextField = new JTextField();
    private final JTextField stateTextField = new JTextField();
    private final JDateChooser dateChooser = new JDateChooser();
    private final JButton next;
    private final ButtonGroup genderGroup = new ButtonGroup();
    private final ButtonGroup maritalStatusGroup = new ButtonGroup();

    private JLabel addLabel(String text, int fontSize, int x, int y, int width, int height) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Raleway", Font.BOLD, fontSize));
        label.setBounds(x, y, width, height);
        add(label);
        return label;
    }

    private void addField(JComponent field, JLabel label) {
        field.setBounds(350, label.getY(), TEXT_FIELD_WIDTH, label.getHeight());
        field.setFont(new Font("Arial", Font.BOLD, 20));
        add(field);
    }

    private void addRadioButtons(JLabel label, ButtonGroup group, String... options) {
        JPanel panel = new JPanel(new GridLayout(0, 3));
        panel.setOpaque(false);
        for (String option : options) {
            JRadioButton button = new JRadioButton(option);
            button.setFont(new Font("Arial", Font.BOLD, 16));
            button.setOpaque(false);
            button.setActionCommand(option);
            group.add(button);
            panel.add(button);
        }
        addField(panel, label);
        panel.setSize(TEXT_FIELD_WIDTH, label.getHeight() * ((options.length + 2) / 3));
    }

    SingUpOne(){
        setLayout(null);
        
        formHeading = addLabel("APPLICATION FORM NO. " + formNumber, 38, 140, 20, 650, 40);

        addLabel("Page 1: Personal Details", 20, 290, 80, 350, 30);

        JLabel name = addLabel("Name: ", 20, 100, 160, 100, 30);
        addField(nameTextField, name);

        JLabel fname = addLabel("Father's Name: ", 20, 100, 215, 200, 30);
        addField(fnameTextField, fname);

        JLabel dob = addLabel("Date of Birth: ", 20, 100, 270, 220, 30);
        dateChooser.setDateFormatString("dd.MM.yyyy");
        dateChooser.setMaxSelectableDate(new java.util.Date());
        addField(dateChooser, dob);

        JLabel gender = addLabel("Gender: ", 20, 100, 325, 200, 30);
        addRadioButtons(gender, genderGroup, "Male", "Female");

        JLabel emailAddress = addLabel("Email Address: ", 20, 100, 380, 200, 30);
        addField(emailAddressTextField, emailAddress);

        JLabel maritalStatus = addLabel("Marital Status: ", 20, 100, 435, 200, 30);
        addRadioButtons(maritalStatus, maritalStatusGroup, "Single", "Married", "Other");

        JLabel address = addLabel("Address: ", 20, 100, 490, 200, 30);
        addField(addressTextField, address);

        JLabel city = addLabel("City: ", 20, 100, 545, 200, 30);
        addField(cityTextField, city);

        JLabel pinCode = addLabel("Pin Code: ", 20, 100, 600, 200, 30);
        addField(pinCodeTextField, pinCode);

        JLabel state = addLabel("State: ", 20, 100, 655, 200, 30);
        addField(stateTextField, state);

        next =  new JButton("NEXT");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Ralway", Font.BOLD,14));
        next.setBounds(620, 720, 80, 30);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.white);

        setSize(850, 820);
        setVisible(true);
        setLocation(350, 10);
    }

    public static void main(String[] args) {
        new SingUpOne();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String formNo = Integer.toString(formNumber);
        String name = nameTextField.getText();
        String fname = fnameTextField.getText();
        Date dob = dateChooser.getDate();
        String email = emailAddressTextField.getText();
        String address = addressTextField.getText();
        String city = cityTextField.getText();
        String pinCode = pinCodeTextField.getText();
        String state = stateTextField.getText();

        if (name.trim().isEmpty() || dob == null) {
            JOptionPane.showMessageDialog(this, "Please enter your name and date of birth.");
            return;
        }
        if (genderGroup.getSelection() == null || maritalStatusGroup.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Please select your gender and marital status.");
            return;
        }
        String gender = genderGroup.getSelection().getActionCommand();
        String maritalStatus = maritalStatusGroup.getSelection().getActionCommand();

        try (Connection connection = Conn.open()) {
            if (insertSignup(connection, formNo, name, fname, dob, gender, email,
                    maritalStatus, address, city, pinCode, state) == 1) {
                clearFields(dateChooser, genderGroup, maritalStatusGroup, nameTextField,
                        fnameTextField, emailAddressTextField, addressTextField, cityTextField,
                        pinCodeTextField, stateTextField);
                int previous = formNumber;
                do {
                    formNumber = 1000 + random.nextInt(9000);
                } while (formNumber == previous);
                formHeading.setText("APPLICATION FORM NO. " + formNumber);
                JOptionPane.showMessageDialog(this, "Registration successful!");
                nameTextField.requestFocusInWindow();
            }
        } catch (SQLException exception) {
            exception.printStackTrace();
            JOptionPane.showMessageDialog(this, "Could not save your registration.",
                    "Database error", JOptionPane.ERROR_MESSAGE);
        }
    }

    static void clearFields(JDateChooser date, ButtonGroup gender, ButtonGroup maritalStatus,
                            JTextField... fields) {
        for (JTextField field : fields) {
            field.setText("");
        }
        date.setDate(null);
        gender.clearSelection();
        maritalStatus.clearSelection();
    }

    static int insertSignup(Connection connection, String formNo, String name, String fname,
                            Date dob, String gender, String email, String maritalStatus,
                            String address, String city, String pinCode, String state) throws SQLException {
        String query = "INSERT INTO signup (form_no, name, father_name, date_of_birth, gender, "
                + "email, marital_status, address, city, pin_code, state) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, formNo);
            ps.setString(2, name);
            ps.setString(3, fname);
            ps.setDate(4, new java.sql.Date(dob.getTime()));
            ps.setString(5, gender);
            ps.setString(6, email);
            ps.setString(7, maritalStatus);
            ps.setString(8, address);
            ps.setString(9, city);
            ps.setString(10, pinCode);
            ps.setString(11, state);

            return ps.executeUpdate();
        }
    }
}
