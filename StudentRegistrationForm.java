import javax.swing.*;
import java.awt.*;
import java.io.*;

public class StudentRegistrationForm {
    public static void main(String[] args) {
        // Create main frame
        JFrame frame = new JFrame("Student Registration Form");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 600);
        frame.setLayout(new BorderLayout());

        // --- 🌷 Pastel Background Colors ---
        Color pastelBlue = new Color(200, 220, 255);
        Color pastelPink = new Color(255, 210, 220);
        Color pastelPurple = new Color(230, 210, 255);
        Color pastelWhite = new Color(245, 245, 255);

        // Main panel background
        frame.getContentPane().setBackground(pastelWhite);

        // Header
        JLabel title = new JLabel("Student Registration Form", JLabel.CENTER);
        title.setFont(new Font("Poppins", Font.BOLD, 24));
        title.setForeground(new Color(80, 60, 120));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        frame.add(title, BorderLayout.NORTH);

        // Form Panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        formPanel.setBackground(pastelBlue);

        // Labels & Inputs
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel ageLabel = new JLabel("Age:");
        JTextField ageField = new JTextField();

        JLabel genderLabel = new JLabel("Gender:");
        String[] genders = {"Select", "Male", "Female", "Other"};
        JComboBox<String> genderBox = new JComboBox<>(genders);

        JLabel courseLabel = new JLabel("Course:");
        JTextField courseField = new JTextField();

        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();

        // Set fonts for labels
        JLabel[] labels = {nameLabel, ageLabel, genderLabel, courseLabel, emailLabel};
        for (JLabel label : labels) {
            label.setFont(new Font("Poppins", Font.PLAIN, 16));
            label.setForeground(new Color(50, 30, 80));
        }

        // Add to form
        formPanel.add(nameLabel); formPanel.add(nameField);
        formPanel.add(ageLabel); formPanel.add(ageField);
        formPanel.add(genderLabel); formPanel.add(genderBox);
        formPanel.add(courseLabel); formPanel.add(courseField);
        formPanel.add(emailLabel); formPanel.add(emailField);
        frame.add(formPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.setBackground(pastelPurple);

        JButton submitBtn = new JButton("Submit");
        JButton clearBtn = new JButton("Clear");
        JButton viewBtn = new JButton("View All Students");

        JButton[] buttons = {submitBtn, clearBtn, viewBtn};
        for (JButton btn : buttons) {
            btn.setFont(new Font("Poppins", Font.BOLD, 14));
            btn.setFocusPainted(false);
            btn.setBackground(pastelPink);
            btn.setForeground(new Color(60, 30, 70));
            btn.setBorder(BorderFactory.createLineBorder(new Color(180, 150, 200), 2, true));
            btn.setPreferredSize(new Dimension(140, 35));
        }

        buttonPanel.add(submitBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(viewBtn);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // --- Submit Button Logic ---
        submitBtn.addActionListener(e -> {
            String name = nameField.getText();
            String age = ageField.getText();
            String gender = (String) genderBox.getSelectedItem();
            String course = courseField.getText();
            String email = emailField.getText();

            if (name.isEmpty() || age.isEmpty() || course.isEmpty() || email.isEmpty() || gender.equals("Select")) {
                JOptionPane.showMessageDialog(frame, "⚠️ Please fill all fields properly!");
            } else {
                try (FileWriter writer = new FileWriter("students.txt", true)) {
                    writer.write("Name: " + name + "\n");
                    writer.write("Age: " + age + "\n");
                    writer.write("Gender: " + gender + "\n");
                    writer.write("Course: " + course + "\n");
                    writer.write("Email: " + email + "\n");
                    writer.write("--------------------------------------\n");
                    JOptionPane.showMessageDialog(frame, "✅ Registration Successful!");
                    nameField.setText(""); ageField.setText("");
                    genderBox.setSelectedIndex(0);
                    courseField.setText(""); emailField.setText("");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "❌ Error saving data!");
                }
            }
        });

        // --- Clear Button Logic ---
        clearBtn.addActionListener(e -> {
            nameField.setText("");
            ageField.setText("");
            genderBox.setSelectedIndex(0);
            courseField.setText("");
            emailField.setText("");
        });

        // --- View Button Logic ---
        viewBtn.addActionListener(e -> {
            File file = new File("students.txt");
            if (!file.exists()) {
                JOptionPane.showMessageDialog(frame, "No student records found yet!");
                return;
            }

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                }

                JTextArea textArea = new JTextArea(content.toString());
                textArea.setEditable(false);
                textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
                textArea.setBackground(pastelBlue);
                textArea.setForeground(new Color(50, 30, 80));

                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(400, 300));

                JOptionPane.showMessageDialog(frame, scrollPane, "All Registered Students", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error reading data!");
            }
        });

        // Show frame
        frame.setVisible(true);
    }
}


