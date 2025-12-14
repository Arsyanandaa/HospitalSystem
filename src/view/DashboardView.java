package view;

import model.Patient;
import model.User;
import util.Database;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

public class DashboardView extends JFrame {
    private User currentUser;
    private JTable patientTable;
    private DefaultTableModel tableModel;
    private JLabel totalPatientsLabel;

    public DashboardView(User user) {
        this.currentUser = user;

        setTitle("Hospital System - Dashboard");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadPatientData();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(127, 17, 17));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Top Panel (Header)
        JPanel topPanel = createTopPanel();
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Center Panel (Table)
        JPanel centerPanel = createCenterPanel();
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Bottom Panel (Buttons)
        JPanel bottomPanel = createBottomPanel();
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(127, 17, 17));
        topPanel.setPreferredSize(new Dimension(0, 100));
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Left side
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(127, 17, 17));

        JLabel titleLabel = new JLabel("UMM Management Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);

        JLabel userLabel = new JLabel("Logged in as: " + currentUser.getUsername() +
                " (" + currentUser.getRole() + ")");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(new Color(127, 17, 17));

        leftPanel.add(titleLabel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        leftPanel.add(userLabel);

        // Right side
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        rightPanel.setBackground(new Color(127, 17, 17));

        totalPatientsLabel = new JLabel("Total Patients: 0");
        totalPatientsLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        totalPatientsLabel.setForeground(Color.WHITE);
        totalPatientsLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        JLabel dateLabel = new JLabel("Date: " + java.time.LocalDate.now().toString());
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        dateLabel.setForeground(new Color(127, 17, 17));
        dateLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        rightPanel.add(totalPatientsLabel);
        rightPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        rightPanel.add(dateLabel);

        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(rightPanel, BorderLayout.EAST);

        return topPanel;
    }

    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(127, 17, 17));
        centerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(127, 17, 17), 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        // Table
        String[] columnNames = {"ID", "Name", "Age", "Gender", "Address",
                "Phone", "Disease", "Doctor"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        patientTable = new JTable(tableModel);
        patientTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        patientTable.setRowHeight(35);
        patientTable.setSelectionBackground(new Color(127, 17, 17));
        patientTable.setSelectionForeground(Color.WHITE);
        patientTable.setGridColor(new Color(127, 17, 17));
        patientTable.setShowVerticalLines(true);
        patientTable.setShowHorizontalLines(true);
        patientTable.setBackground(new Color(255, 230, 230));

        // Table Header Styling
        JTableHeader header = patientTable.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(new Color(127, 17, 17));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 40));

        // Center align cells
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        patientTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        patientTable.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        patientTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);

        // Column widths
        patientTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        patientTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        patientTable.getColumnModel().getColumn(2).setPreferredWidth(60);
        patientTable.getColumnModel().getColumn(3).setPreferredWidth(80);
        patientTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        patientTable.getColumnModel().getColumn(5).setPreferredWidth(120);
        patientTable.getColumnModel().getColumn(6).setPreferredWidth(150);
        patientTable.getColumnModel().getColumn(7).setPreferredWidth(120);

        JScrollPane scrollPane = new JScrollPane(patientTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(127, 17, 17)));

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        return centerPanel;
    }

    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        bottomPanel.setBackground(new Color(127, 17, 17));

        RoundedButton addButton = new RoundedButton("Add Patient");
        styleButton(addButton, new Color(46, 204, 113));
        addButton.addActionListener(e -> openAddPatientForm());

        RoundedButton updateButton = new RoundedButton("Update Patient");
        styleButton(updateButton, new Color(241, 196, 15));
        updateButton.addActionListener(e -> openUpdatePatientForm());

        RoundedButton deleteButton = new RoundedButton("Delete Patient");
        styleButton(deleteButton, new Color(231, 76, 60));
        deleteButton.addActionListener(e -> deletePatient());

        RoundedButton refreshButton = new RoundedButton("Refresh");
        styleButton(refreshButton, new Color(127, 17, 17));
        refreshButton.addActionListener(e -> loadPatientData());

        RoundedButton logoutButton = new RoundedButton("Logout");
        styleButton(logoutButton, new Color(149, 165, 166));
        logoutButton.addActionListener(e -> logout());

        bottomPanel.add(addButton);
        bottomPanel.add(updateButton);
        bottomPanel.add(deleteButton);
        bottomPanel.add(refreshButton);
        bottomPanel.add(logoutButton);

        return bottomPanel;
    }

    private void styleButton(RoundedButton button, Color color) {
        button.setPreferredSize(new Dimension(160, 45));
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // read
    public void loadPatientData() {
        tableModel.setRowCount(0);
        List<Patient> patients = Database.getInstance().getPatientManager().getAllPatients();

        for (Patient patient : patients) {
            Object[] row = {
                    patient.getId(),
                    patient.getName(),
                    patient.getAge(),
                    patient.getGender(),
                    patient.getAddress(),
                    patient.getPhoneNumber(),
                    patient.getDisease(),
                    patient.getDoctorAssigned()
            };
            tableModel.addRow(row);
        }

        totalPatientsLabel.setText("Total Patients: " + patients.size());
    }

    //create
    private void openAddPatientForm() {
        AddPatientView addView = new AddPatientView(this);
        addView.setVisible(true);
    }

    //update
    private void openUpdatePatientForm() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a patient to update!",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int patientId = (int) tableModel.getValueAt(selectedRow, 0);
        Patient patient = Database.getInstance().getPatientManager().getPatientById(patientId);

        if (patient != null) {
            AddPatientView updateView = new AddPatientView(this, patient);
            updateView.setVisible(true);
        }
    }

    //delete
    private void deletePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a patient to delete!",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int patientId = (int) tableModel.getValueAt(selectedRow, 0);
        String patientName = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete patient: " + patientName + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = Database.getInstance().getPatientManager().deletePatient(patientId);
            if (success) {
                JOptionPane.showMessageDialog(this,
                        "Patient deleted successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                loadPatientData();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to delete patient!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Confirm Logout", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginView().setVisible(true);
        }
    }

    // ✅ Rounded Button Class - TANPA method loadPatientData()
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
