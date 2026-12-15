package org.example;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class SingUpOne extends JFrame {
    private static final int TEXT_FIELD_WIDTH = 350;

    private final JTextField nameTextField = new JTextField();
    private final JTextField fnameTextField = new JTextField();
    private final JTextField emailAddressTextField = new JTextField();
    private final JTextField addressTextField = new JTextField();
    private final JTextField cityTextField = new JTextField();
    private final JTextField pinCodeTextField = new JTextField();
    private final JTextField stateTextField = new JTextField();
    private final JDateChooser dateChooser = new JDateChooser();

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

    private void addRadioButtons(JLabel label, String... options) {
        JPanel panel = new JPanel(new GridLayout(0, 3));
        panel.setOpaque(false);
        ButtonGroup group = new ButtonGroup();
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
        
        Random ran = new Random();
        long random = Math.abs((ran.nextLong() % 9000L) + 1000L);

        addLabel("APPLICATION FORM NO. " + random, 38, 140, 20, 650, 40);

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
        addRadioButtons(gender, "Male", "Female");

        JLabel emailAddress = addLabel("Email Address: ", 20, 100, 380, 200, 30);
        addField(emailAddressTextField, emailAddress);

        JLabel maritalStatus = addLabel("Marital Status: ", 20, 100, 435, 200, 30);
        addRadioButtons(maritalStatus, "Single", "Married", "Other");

        JLabel address = addLabel("Address: ", 20, 100, 490, 200, 30);
        addField(addressTextField, address);

        JLabel city = addLabel("City: ", 20, 100, 545, 200, 30);
        addField(cityTextField, city);

        JLabel pinCode = addLabel("Pin Code: ", 20, 100, 600, 200, 30);
        addField(pinCodeTextField, pinCode);

        JLabel state = addLabel("State: ", 20, 100, 655, 200, 30);
        addField(stateTextField, state);

        JButton next =  new JButton("NEXT");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Ralway", Font.BOLD,14));
        next.setBounds(620, 720, 80, 30);
        add(next);

        getContentPane().setBackground(Color.white);

        setSize(850, 820);
        setVisible(true);
        setLocation(350, 10);
    }

    public static void main(String[] args) {
        new SingUpOne();
    }
}
