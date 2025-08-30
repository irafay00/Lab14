package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame implements ActionListener {
    
    private JTextField nameField, emailField, phoneField;
    private JPasswordField passwordField;
    private JComboBox<String> countryBox;
    private JRadioButton maleBtn, femaleBtn, otherBtn;
    private JCheckBox termsCheck;
    private JButton submitBtn, resetBtn;
    private JTextArea outputArea;

    public RegistrationForm() {
        setTitle("Registration Form");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(8, 2, 10, 10));

        
        formPanel.add(new JLabel("Full Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        
        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        
        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        
        formPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        formPanel.add(passwordField);

        
        formPanel.add(new JLabel("Gender:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        otherBtn = new JRadioButton("Other");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn);
        genderGroup.add(femaleBtn);
        genderGroup.add(otherBtn);
        genderPanel.add(maleBtn);
        genderPanel.add(femaleBtn);
        genderPanel.add(otherBtn);
        formPanel.add(genderPanel);

        
        formPanel.add(new JLabel("Country:"));
        String[] countries = {"Pakistan", "India", "USA", "UK", "Canada", "Other"};
        countryBox = new JComboBox<>(countries);
        formPanel.add(countryBox);

        
        formPanel.add(new JLabel("Agree to Terms:"));
        termsCheck = new JCheckBox("I Accept");
        formPanel.add(termsCheck);


        submitBtn = new JButton("Submit");
        resetBtn = new JButton("Reset");
        formPanel.add(submitBtn);
        formPanel.add(resetBtn);

        add(formPanel, BorderLayout.NORTH);

        
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Arial", Font.PLAIN, 14));
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        
        submitBtn.addActionListener(this);
        resetBtn.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitBtn) {
            if (!termsCheck.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please accept terms & conditions!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String name = nameField.getText();
            String email = emailField.getText();
            String phone = phoneField.getText();
            String password = new String(passwordField.getPassword());
            String gender = maleBtn.isSelected() ? "Male" : (femaleBtn.isSelected() ? "Female" : "Other");
            String country = (String) countryBox.getSelectedItem();


            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            
            outputArea.setText("✅ Registration Successful!\n\n" +
                    "Name: " + name + "\n" +
                    "Email: " + email + "\n" +
                    "Phone: " + phone + "\n" +
                    "Gender: " + gender + "\n" +
                    "Country: " + country + "\n" +
                    "Password: " + password);
        } else if (e.getSource() == resetBtn) {
            nameField.setText("");
            emailField.setText("");
            phoneField.setText("");
            passwordField.setText("");
            maleBtn.setSelected(false);
            femaleBtn.setSelected(false);
            otherBtn.setSelected(false);
            countryBox.setSelectedIndex(0);
            termsCheck.setSelected(false);
            outputArea.setText("");
        }
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}
