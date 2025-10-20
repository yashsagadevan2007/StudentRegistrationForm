import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StudentRegistrationForm extends JFrame implements ActionListener {

    private JTextField nameField, regNoField;
    private JRadioButton male, female;
    private JComboBox<String> deptBox;
    private JCheckBox cLang, javaLang, pythonLang;
    private JButton submitButton, clearButton;
    private ButtonGroup genderGroup;

    public StudentRegistrationForm() {
        setTitle("Student Registration Form");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("Student Registration", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(60, 10, 260, 30);
        add(title);

        // Labels
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 60, 100, 25);
        add(nameLabel);

        JLabel regLabel = new JLabel("Reg No:");
        regLabel.setBounds(50, 100, 100, 25);
        add(regLabel);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 140, 100, 25);
        add(genderLabel);

        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setBounds(50, 180, 100, 25);
        add(deptLabel);

        JLabel langLabel = new JLabel("Languages:");
        langLabel.setBounds(50, 220, 100, 25);
        add(langLabel);

        // Text fields
        nameField = new JTextField();
        nameField.setBounds(150, 60, 180, 25);
        add(nameField);

        regNoField = new JTextField();
        regNoField.setBounds(150, 100, 180, 25);
        add(regNoField);

        // Gender buttons
        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        male.setBounds(150, 140, 70, 25);
        female.setBounds(230, 140, 80, 25);
        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);
        add(male);
        add(female);

        // Department combo box
        String[] departments = {"Select", "IT", "CSE", "ECE", "EEE", "MECH"};
        deptBox = new JComboBox<>(departments);
        deptBox.setBounds(150, 180, 180, 25);
        add(deptBox);

        // Checkboxes for programming languages
        cLang = new JCheckBox("C");
        javaLang = new JCheckBox("Java");
        pythonLang = new JCheckBox("Python");
        cLang.setBounds(150, 220, 60, 25);
        javaLang.setBounds(210, 220, 70, 25);
        pythonLang.setBounds(280, 220, 80, 25);
        add(cLang);
        add(javaLang);
        add(pythonLang);

        // Buttons
        submitButton = new JButton("Submit");
        submitButton.setBounds(80, 300, 100, 30);
        submitButton.addActionListener(this);
        add(submitButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(200, 300, 100, 30);
        clearButton.addActionListener(this);
        add(clearButton);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String name = nameField.getText().trim();
            String regNo = regNoField.getText().trim();
            String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female" : "Not Selected";
            String dept = (String) deptBox.getSelectedItem();

            StringBuilder languages = new StringBuilder();
            if (cLang.isSelected()) languages.append("C ");
            if (javaLang.isSelected()) languages.append("Java ");
            if (pythonLang.isSelected()) languages.append("Python ");
            if (languages.isEmpty()) languages.append("None");

            if (name.isEmpty() || regNo.isEmpty() || dept.equals("Select")) {
                JOptionPane.showMessageDialog(this, "Please fill all required fields!");
                return;
            }

            String info = "Name: " + name +
                          "\nReg No: " + regNo +
                          "\nGender: " + gender +
                          "\nDepartment: " + dept +
                          "\nLanguages: " + languages;

            JOptionPane.showMessageDialog(this, info, "Student Details", JOptionPane.INFORMATION_MESSAGE);
        } 
        else if (e.getSource() == clearButton) {
            nameField.setText("");
            regNoField.setText("");
            genderGroup.clearSelection();
            deptBox.setSelectedIndex(0);
            cLang.setSelected(false);
            javaLang.setSelected(false);
            pythonLang.setSelected(false);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistrationForm().setVisible(true));
    }
}
