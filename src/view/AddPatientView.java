package view;

import model.Patient;
import util.Database;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class AddPatientView extends JFrame {
    private DashboardView parentView;
    private Patient patientToUpdate;
    private boolean isUpdateMode;

    private JTextField nameField;
    private JTextField ageField;
    private JComboBox<String> genderComboBox;
    private JTextField addressField;
    private JTextField phoneField;
    private JTextField diseaseField;
    private JTextField doctorField;

    public AddPatientView(DashboardView parent) {
        this(parent, null);
    }

    public AddPatientView(DashboardView parent, Patient patient) {
        this.parentView = parent;
        this.patientToUpdate = patient;
        this.isUpdateMode = (patient != null);

        setTitle(isUpdateMode ? "Update Patient" : "Add New Patient");
        setSize(500, 800);  // ✅ UBAH dari 700 ke 800
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(parent);
        setResizable(true);  // ✅ Izinkan resize

        initComponents();

        if (isUpdateMode) {
            fillFormWithPatientData();
        }
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 248, 255));

        // Header Panel
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Form Panel dengan ScrollPane ✅
        JPanel formPanel = createFormPanel();
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Button Panel
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setPreferredSize(new Dimension(500, 100));
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));

        JLabel iconLabel = new JLabel(isUpdateMode ? "✏️" : "➕");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        iconLabel.setForeground(Color.WHITE);
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel(isUpdateMode ? "Update Patient Data" : "Add New Patient");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(Box.createVerticalGlue());
        headerPanel.add(iconLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalGlue());

        return headerPanel;
    }

    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(new Color(240, 248, 255));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.gridx = 0;

        // Name
        gbc.gridy = 0;
        formPanel.add(createLabel("Full Name *"), gbc);

        nameField = createTextField();
        gbc.gridy = 1;
        formPanel.add(nameField, gbc);

        // Age
        gbc.gridy = 2;
        formPanel.add(createLabel("Age *"), gbc);

        ageField = createTextField();
        gbc.gridy = 3;
        formPanel.add(ageField, gbc);

        // Gender
        gbc.gridy = 4;
        formPanel.add(createLabel("Gender *"), gbc);

        String[] genders = {"Laki-laki", "Perempuan"};
        genderComboBox = new JComboBox<>(genders);
        genderComboBox.setPreferredSize(new Dimension(380, 40));
        genderComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        genderComboBox.setBackground(Color.WHITE);
        genderComboBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        gbc.gridy = 5;
        formPanel.add(genderComboBox, gbc);

        // Address
        gbc.gridy = 6;
        formPanel.add(createLabel("Address *"), gbc);

        addressField = createTextField();
        gbc.gridy = 7;
        formPanel.add(addressField, gbc);

        // Phone Number
        gbc.gridy = 8;
        formPanel.add(createLabel("Phone Number *"), gbc);

        phoneField = createTextField();
        gbc.gridy = 9;
        formPanel.add(phoneField, gbc);

        // Disease
        gbc.gridy = 10;
        formPanel.add(createLabel("Disease/Diagnosis *"), gbc);

        diseaseField = createTextField();
        gbc.gridy = 11;
        formPanel.add(diseaseField, gbc);

        // Doctor Assigned ✅ SUDAH BENAR
        gbc.gridy = 12;
        formPanel.add(createLabel("Doctor Assigned *"), gbc);

        doctorField = createTextField();
        gbc.gridy = 13;
        formPanel.add(doctorField, gbc);

        return formPanel;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(52, 73, 94));
        return label;
    }

    private JTextField createTextField() {
        JTextField textField = new JTextField();
        textField.setPreferredSize(new Dimension(380, 40));
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        return textField;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 20));
        buttonPanel.setBackground(new Color(240, 248, 255));

        RoundedButton saveButton = new RoundedButton(isUpdateMode ? "Update" : "Save");
        saveButton.setPreferredSize(new Dimension(150, 45));
        saveButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveButton.setBackground(new Color(46, 204, 113));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);
        saveButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        saveButton.addActionListener(e -> handleSave());

        RoundedButton cancelButton = new RoundedButton("Cancel");
        cancelButton.setPreferredSize(new Dimension(150, 45));
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelButton.setBackground(new Color(149, 165, 166));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        return buttonPanel;
    }

    private void fillFormWithPatientData() {
        if (patientToUpdate != null) {
            nameField.setText(patientToUpdate.getName());
            ageField.setText(String.valueOf(patientToUpdate.getAge()));
            genderComboBox.setSelectedItem(patientToUpdate.getGender());
            addressField.setText(patientToUpdate.getAddress());
            phoneField.setText(patientToUpdate.getPhoneNumber());
            diseaseField.setText(patientToUpdate.getDisease());
            doctorField.setText(patientToUpdate.getDoctorAssigned());
        }
    }

    private void handleSave() {
        // Validasi semua field
        String name = nameField.getText().trim();
        String ageStr = ageField.getText().trim();
        String gender = (String) genderComboBox.getSelectedItem();
        String address = addressField.getText().trim();
        String phone = phoneField.getText().trim();
        String disease = diseaseField.getText().trim();
        String doctor = doctorField.getText().trim();

        // Validasi Name
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Full Name belum terisi!",
                    "Validasi Error", JOptionPane.WARNING_MESSAGE);
            nameField.requestFocus();
            return;
        }

        // Validasi Age
        if (ageStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Age belum terisi!",
                    "Validasi Error", JOptionPane.WARNING_MESSAGE);
            ageField.requestFocus();
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageStr);
            if (age <= 0 || age > 150) {
                JOptionPane.showMessageDialog(this, "Age harus antara 1-150!",
                        "Validasi Error", JOptionPane.WARNING_MESSAGE);
                ageField.requestFocus();
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Age harus berupa angka!",
                    "Validasi Error", JOptionPane.WARNING_MESSAGE);
            ageField.requestFocus();
            return;
        }

        // Validasi Address
        if (address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Address belum terisi!",
                    "Validasi Error", JOptionPane.WARNING_MESSAGE);
            addressField.requestFocus();
            return;
        }

        // Validasi Phone Number
        if (phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Phone Number belum terisi!",
                    "Validasi Error", JOptionPane.WARNING_MESSAGE);
            phoneField.requestFocus();
            return;
        }

        // Validasi format nomor telepon (harus angka)
        if (!phone.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Phone Number harus berupa angka!",
                    "Validasi Error", JOptionPane.WARNING_MESSAGE);
            phoneField.requestFocus();
            return;
        }

        // Validasi Disease
        if (disease.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Disease/Diagnosis belum terisi!",
                    "Validasi Error", JOptionPane.WARNING_MESSAGE);
            diseaseField.requestFocus();
            return;
        }

        // Validasi Doctor
        if (doctor.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Doctor Assigned belum terisi!",
                    "Validasi Error", JOptionPane.WARNING_MESSAGE);
            doctorField.requestFocus();
            return;
        }

        // Proses Save atau Update
        if (isUpdateMode) {
            boolean success = Database.getInstance().getPatientManager().updatePatient(
                    patientToUpdate.getId(), name, age, gender, address, phone, disease, doctor
            );

            if (success) {
                JOptionPane.showMessageDialog(this,
                        "Patient data updated successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                parentView.loadPatientData();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to update patient data!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            Patient newPatient = Database.getInstance().getPatientManager().createPatient(
                    name, age, gender, address, phone, disease, doctor
            );

            if (newPatient != null) {
                JOptionPane.showMessageDialog(this,
                        "Patient added successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                parentView.loadPatientData();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to add patient!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Rounded Button Class
    class RoundedButton extends JButton {
        public RoundedButton(String text) {
            super(text);
            setContentAreaFilled(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (getModel().isPressed()) {
                g2.setColor(getBackground().darker());
            } else if (getModel().isRollover()) {
                g2.setColor(getBackground().brighter());
            } else {
                g2.setColor(getBackground());
            }

            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 15, 15));
            g2.dispose();

            super.paintComponent(g);
        }
    }
}