import java.awt.*;
import java.util.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class HospitalManagementSystem extends JFrame {
    private DefaultTableModel patientTableModel;
    private DefaultTableModel doctorTableModel;
    private DefaultTableModel appointmentTableModel;
    
    private JTable patientTable;
    private JTable doctorTable;
    private JTable appointmentTable;
    
    private JTextField patientNameField, patientPhoneField, patientEmailField, patientAddressField;
    private JTextField doctorNameField, doctorSpecialityField, doctorPhoneField;
    private JTextField doctorAvailabilityField;
    
    private JComboBox<String> doctorSelector;
    private JTextField appointmentDateField, appointmentTimeField;
    private JComboBox<String> patientSelector;
    
    private JLabel patientCountLabel, doctorCountLabel, appointmentCountLabel;
    
    private java.util.List<Patient> patients = new ArrayList<>();
    private java.util.List<Doctor> doctors = new ArrayList<>();
    private java.util.List<Appointment> appointments = new ArrayList<>();

    public HospitalManagementSystem() {
        super("Hospital Management System");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1200, 700));
        
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        JTabbedPane tabbedPane = new JTabbedPane();
        
        tabbedPane.addTab("Patient Management", createPatientManagementPanel());
        tabbedPane.addTab("Doctor Management", createDoctorManagementPanel());
        tabbedPane.addTab("Appointments", createAppointmentManagementPanel());
        tabbedPane.addTab("Reports", createReportsPanel());
        
        add(tabbedPane);
        setVisible(true);
    }
    
    // ==================== PATIENT MANAGEMENT ====================
    private JPanel createPatientManagementPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Form Panel
        JPanel formPanel = createPatientFormPanel();
        
        // Table Panel
        JPanel tablePanel = createPatientTablePanel();
        
        mainPanel.add(formPanel, BorderLayout.WEST);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        return mainPanel;
    }
    
    private JPanel createPatientFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Patient"));
        formPanel.setPreferredSize(new Dimension(320, 500));
        
        patientNameField = addLabeledTextField(formPanel, "Patient Name:");
        patientPhoneField = addLabeledTextField(formPanel, "Phone Number:");
        patientEmailField = addLabeledTextField(formPanel, "Email:");
        patientAddressField = addLabeledTextField(formPanel, "Address:");
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton addButton = new JButton("Add Patient");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");
        
        addButton.addActionListener(e -> addPatient());
        updateButton.addActionListener(e -> updatePatient());
        deleteButton.addActionListener(e -> deletePatient());
        clearButton.addActionListener(e -> clearPatientForm());
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(buttonPanel);
        
        return formPanel;
    }
    
    private JPanel createPatientTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statsPanel.add(new JLabel("Total Patients: "));
        patientCountLabel = new JLabel("0");
        statsPanel.add(patientCountLabel);
        
        String[] columnNames = {"Patient ID", "Name", "Phone", "Email", "Address"};
        patientTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        patientTable = new JTable(patientTableModel);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patientTable.getSelectionModel().addListSelectionListener(e -> loadPatientForm());
        patientTable.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(patientTable);
        
        tablePanel.add(statsPanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        return tablePanel;
    }
    
    // ==================== DOCTOR MANAGEMENT ====================
    private JPanel createDoctorManagementPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JPanel formPanel = createDoctorFormPanel();
        JPanel tablePanel = createDoctorTablePanel();
        
        mainPanel.add(formPanel, BorderLayout.WEST);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        return mainPanel;
    }
    
    private JPanel createDoctorFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Doctor"));
        formPanel.setPreferredSize(new Dimension(320, 500));
        
        doctorNameField = addLabeledTextField(formPanel, "Doctor Name:");
        doctorSpecialityField = addLabeledTextField(formPanel, "Speciality:");
        doctorPhoneField = addLabeledTextField(formPanel, "Phone Number:");
        doctorAvailabilityField = addLabeledTextField(formPanel, "Availability (e.g., Mon-Fri):");
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton addButton = new JButton("Add Doctor");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");
        
        addButton.addActionListener(e -> addDoctor());
        updateButton.addActionListener(e -> updateDoctor());
        deleteButton.addActionListener(e -> deleteDoctor());
        clearButton.addActionListener(e -> clearDoctorForm());
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(buttonPanel);
        
        return formPanel;
    }
    
    private JPanel createDoctorTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statsPanel.add(new JLabel("Total Doctors: "));
        doctorCountLabel = new JLabel("0");
        statsPanel.add(doctorCountLabel);
        
        String[] columnNames = {"Doctor ID", "Name", "Speciality", "Phone", "Availability"};
        doctorTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        doctorTable = new JTable(doctorTableModel);
        doctorTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        doctorTable.getSelectionModel().addListSelectionListener(e -> loadDoctorForm());
        doctorTable.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(doctorTable);
        
        tablePanel.add(statsPanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        return tablePanel;
    }
    
    // ==================== APPOINTMENT MANAGEMENT ====================
    private JPanel createAppointmentManagementPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JPanel formPanel = createAppointmentFormPanel();
        JPanel tablePanel = createAppointmentTablePanel();
        
        mainPanel.add(formPanel, BorderLayout.WEST);
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        return mainPanel;
    }
    
    private JPanel createAppointmentFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createTitledBorder("Book Appointment"));
        formPanel.setPreferredSize(new Dimension(320, 500));
        
        // Patient Selector
        formPanel.add(new JLabel("Select Patient:"));
        patientSelector = new JComboBox<>();
        patientSelector.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        formPanel.add(patientSelector);
        formPanel.add(Box.createVerticalStrut(10));
        
        // Doctor Selector
        formPanel.add(new JLabel("Select Doctor:"));
        doctorSelector = new JComboBox<>();
        doctorSelector.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        formPanel.add(doctorSelector);
        formPanel.add(Box.createVerticalStrut(10));
        
        appointmentDateField = addLabeledTextField(formPanel, "Appointment Date (yyyy-MM-dd):");
        appointmentTimeField = addLabeledTextField(formPanel, "Appointment Time (HH:mm):");
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton bookButton = new JButton("Book Appointment");
        JButton cancelButton = new JButton("Cancel");
        JButton clearButton = new JButton("Clear");
        
        bookButton.addActionListener(e -> bookAppointment());
        cancelButton.addActionListener(e -> cancelAppointment());
        clearButton.addActionListener(e -> clearAppointmentForm());
        
        buttonPanel.add(bookButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(clearButton);
        
        formPanel.add(Box.createVerticalStrut(10));
        formPanel.add(buttonPanel);
        
        return formPanel;
    }
    
    private JPanel createAppointmentTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout(10, 10));
        
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statsPanel.add(new JLabel("Total Appointments: "));
        appointmentCountLabel = new JLabel("0");
        statsPanel.add(appointmentCountLabel);
        
        String[] columnNames = {"Appointment ID", "Patient", "Doctor", "Date", "Time", "Status"};
        appointmentTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        appointmentTable = new JTable(appointmentTableModel);
        appointmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        appointmentTable.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(appointmentTable);
        
        tablePanel.add(statsPanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        return tablePanel;
    }
    
    // ==================== REPORTS ====================
    private JPanel createReportsPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        
        JButton patientReportBtn = new JButton("Patient Report");
        JButton doctorReportBtn = new JButton("Doctor Report");
        JButton appointmentReportBtn = new JButton("Appointment Report");
        
        patientReportBtn.addActionListener(e -> showPatientReport());
        doctorReportBtn.addActionListener(e -> showDoctorReport());
        appointmentReportBtn.addActionListener(e -> showAppointmentReport());
        
        buttonPanel.add(patientReportBtn);
        buttonPanel.add(doctorReportBtn);
        buttonPanel.add(appointmentReportBtn);
        
        JTextArea reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(reportArea);
        
        mainPanel.add(buttonPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        return mainPanel;
    }
    
    // ==================== HELPER METHODS ====================
    private JTextField addLabeledTextField(JPanel panel, String label) {
        panel.add(new JLabel(label));
        JTextField textField = new JTextField();
        textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        panel.add(textField);
        panel.add(Box.createVerticalStrut(8));
        return textField;
    }
    
    // ==================== PATIENT OPERATIONS ====================
    private void addPatient() {
        if (patientNameField.getText().isEmpty() || patientPhoneField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Patient patient = new Patient(
            "P" + (patients.size() + 1),
            patientNameField.getText(),
            patientPhoneField.getText(),
            patientEmailField.getText(),
            patientAddressField.getText()
        );
        
        patients.add(patient);
        addPatientToTable(patient);
        updatePatientSelector();
        clearPatientForm();
        JOptionPane.showMessageDialog(this, "Patient added successfully!");
    }
    
    private void addPatientToTable(Patient patient) {
        patientTableModel.addRow(new Object[]{
            patient.getId(),
            patient.getName(),
            patient.getPhone(),
            patient.getEmail(),
            patient.getAddress()
        });
        patientCountLabel.setText(String.valueOf(patients.size()));
    }
    
    private void updatePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient to update!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Patient patient = patients.get(selectedRow);
        patient.setName(patientNameField.getText());
        patient.setPhone(patientPhoneField.getText());
        patient.setEmail(patientEmailField.getText());
        patient.setAddress(patientAddressField.getText());
        
        patientTable.setValueAt(patient.getName(), selectedRow, 1);
        patientTable.setValueAt(patient.getPhone(), selectedRow, 2);
        patientTable.setValueAt(patient.getEmail(), selectedRow, 3);
        patientTable.setValueAt(patient.getAddress(), selectedRow, 4);
        
        clearPatientForm();
        JOptionPane.showMessageDialog(this, "Patient updated successfully!");
    }
    
    private void deletePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            patients.remove(selectedRow);
            patientTableModel.removeRow(selectedRow);
            patientCountLabel.setText(String.valueOf(patients.size()));
            updatePatientSelector();
            clearPatientForm();
        }
    }
    
    private void loadPatientForm() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) return;
        
        Patient patient = patients.get(selectedRow);
        patientNameField.setText(patient.getName());
        patientPhoneField.setText(patient.getPhone());
        patientEmailField.setText(patient.getEmail());
        patientAddressField.setText(patient.getAddress());
    }
    
    private void clearPatientForm() {
        patientNameField.setText("");
        patientPhoneField.setText("");
        patientEmailField.setText("");
        patientAddressField.setText("");
        patientTable.clearSelection();
    }
    
    // ==================== DOCTOR OPERATIONS ====================
    private void addDoctor() {
        if (doctorNameField.getText().isEmpty() || doctorSpecialityField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Doctor doctor = new Doctor(
            "D" + (doctors.size() + 1),
            doctorNameField.getText(),
            doctorSpecialityField.getText(),
            doctorPhoneField.getText(),
            doctorAvailabilityField.getText()
        );
        
        doctors.add(doctor);
        addDoctorToTable(doctor);
        updateDoctorSelector();
        clearDoctorForm();
        JOptionPane.showMessageDialog(this, "Doctor added successfully!");
    }
    
    private void addDoctorToTable(Doctor doctor) {
        doctorTableModel.addRow(new Object[]{
            doctor.getId(),
            doctor.getName(),
            doctor.getSpeciality(),
            doctor.getPhone(),
            doctor.getAvailability()
        });
        doctorCountLabel.setText(String.valueOf(doctors.size()));
    }
    
    private void updateDoctor() {
        int selectedRow = doctorTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a doctor to update!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Doctor doctor = doctors.get(selectedRow);
        doctor.setName(doctorNameField.getText());
        doctor.setSpeciality(doctorSpecialityField.getText());
        doctor.setPhone(doctorPhoneField.getText());
        doctor.setAvailability(doctorAvailabilityField.getText());
        
        doctorTable.setValueAt(doctor.getName(), selectedRow, 1);
        doctorTable.setValueAt(doctor.getSpeciality(), selectedRow, 2);
        doctorTable.setValueAt(doctor.getPhone(), selectedRow, 3);
        doctorTable.setValueAt(doctor.getAvailability(), selectedRow, 4);
        
        clearDoctorForm();
        JOptionPane.showMessageDialog(this, "Doctor updated successfully!");
    }
    
    private void deleteDoctor() {
        int selectedRow = doctorTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a doctor to delete!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            doctors.remove(selectedRow);
            doctorTableModel.removeRow(selectedRow);
            doctorCountLabel.setText(String.valueOf(doctors.size()));
            updateDoctorSelector();
            clearDoctorForm();
        }
    }
    
    private void loadDoctorForm() {
        int selectedRow = doctorTable.getSelectedRow();
        if (selectedRow == -1) return;
        
        Doctor doctor = doctors.get(selectedRow);
        doctorNameField.setText(doctor.getName());
        doctorSpecialityField.setText(doctor.getSpeciality());
        doctorPhoneField.setText(doctor.getPhone());
        doctorAvailabilityField.setText(doctor.getAvailability());
    }
    
    private void clearDoctorForm() {
        doctorNameField.setText("");
        doctorSpecialityField.setText("");
        doctorPhoneField.setText("");
        doctorAvailabilityField.setText("");
        doctorTable.clearSelection();
    }
    
    // ==================== APPOINTMENT OPERATIONS ====================
    private void bookAppointment() {
        if (patientSelector.getSelectedItem() == null || doctorSelector.getSelectedItem() == null ||
            appointmentDateField.getText().isEmpty() || appointmentTimeField.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String patientId = patientSelector.getSelectedItem().toString().split(" - ")[0];
        String doctorId = doctorSelector.getSelectedItem().toString().split(" - ")[0];
        
        Appointment appointment = new Appointment(
            "A" + (appointments.size() + 1),
            patientId,
            doctorId,
            appointmentDateField.getText(),
            appointmentTimeField.getText(),
            "Scheduled"
        );
        
        appointments.add(appointment);
        addAppointmentToTable(appointment);
        clearAppointmentForm();
        JOptionPane.showMessageDialog(this, "Appointment booked successfully!");
    }
    
    private void addAppointmentToTable(Appointment appointment) {
        String patientName = patients.stream()
            .filter(p -> p.getId().equals(appointment.getPatientId()))
            .findFirst()
            .map(Patient::getName)
            .orElse("Unknown");
        
        String doctorName = doctors.stream()
            .filter(d -> d.getId().equals(appointment.getDoctorId()))
            .findFirst()
            .map(Doctor::getName)
            .orElse("Unknown");
        
        appointmentTableModel.addRow(new Object[]{
            appointment.getId(),
            patientName,
            doctorName,
            appointment.getDate(),
            appointment.getTime(),
            appointment.getStatus()
        });
        appointmentCountLabel.setText(String.valueOf(appointments.size()));
    }
    
    private void cancelAppointment() {
        int selectedRow = appointmentTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select an appointment to cancel!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Cancel this appointment?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            Appointment appointment = appointments.get(selectedRow);
            appointment.setStatus("Cancelled");
            appointmentTable.setValueAt("Cancelled", selectedRow, 5);
        }
    }
    
    private void clearAppointmentForm() {
        appointmentDateField.setText("");
        appointmentTimeField.setText("");
        patientSelector.setSelectedIndex(-1);
        doctorSelector.setSelectedIndex(-1);
    }
    
    // ==================== SELECTOR UPDATES ====================
    private void updatePatientSelector() {
        patientSelector.removeAllItems();
        for (Patient p : patients) {
            patientSelector.addItem(p.getId() + " - " + p.getName());
        }
    }
    
    private void updateDoctorSelector() {
        doctorSelector.removeAllItems();
        for (Doctor d : doctors) {
            doctorSelector.addItem(d.getId() + " - " + d.getName() + " (" + d.getSpeciality() + ")");
        }
    }
    
    // ==================== REPORTS ====================
    private void showPatientReport() {
        StringBuilder report = new StringBuilder();
        report.append("========== PATIENT REPORT ==========\n\n");
        report.append(String.format("%-10s %-20s %-15s %-20s %-30s\n", "ID", "Name", "Phone", "Email", "Address"));
        report.append("=".repeat(95)).append("\n");
        
        for (Patient p : patients) {
            report.append(String.format("%-10s %-20s %-15s %-20s %-30s\n",
                p.getId(), p.getName(), p.getPhone(), p.getEmail(), p.getAddress()));
        }
        report.append("\nTotal Patients: ").append(patients.size());
        
        showReportDialog("Patient Report", report.toString());
    }
    
    private void showDoctorReport() {
        StringBuilder report = new StringBuilder();
        report.append("========== DOCTOR REPORT ==========\n\n");
        report.append(String.format("%-10s %-20s %-20s %-15s %-20s\n", "ID", "Name", "Speciality", "Phone", "Availability"));
        report.append("=".repeat(85)).append("\n");
        
        for (Doctor d : doctors) {
            report.append(String.format("%-10s %-20s %-20s %-15s %-20s\n",
                d.getId(), d.getName(), d.getSpeciality(), d.getPhone(), d.getAvailability()));
        }
        report.append("\nTotal Doctors: ").append(doctors.size());
        
        showReportDialog("Doctor Report", report.toString());
    }
    
    private void showAppointmentReport() {
        StringBuilder report = new StringBuilder();
        report.append("========== APPOINTMENT REPORT ==========\n\n");
        report.append(String.format("%-15s %-20s %-20s %-15s %-12s %-12s\n", "ID", "Patient", "Doctor", "Date", "Time", "Status"));
        report.append("=".repeat(94)).append("\n");
        
        for (Appointment a : appointments) {
            String patientName = patients.stream().filter(p -> p.getId().equals(a.getPatientId())).findFirst().map(Patient::getName).orElse("Unknown");
            String doctorName = doctors.stream().filter(d -> d.getId().equals(a.getDoctorId())).findFirst().map(Doctor::getName).orElse("Unknown");
            report.append(String.format("%-15s %-20s %-20s %-15s %-12s %-12s\n",
                a.getId(), patientName, doctorName, a.getDate(), a.getTime(), a.getStatus()));
        }
        report.append("\nTotal Appointments: ").append(appointments.size());
        
        showReportDialog("Appointment Report", report.toString());
    }
    
    private void showReportDialog(String title, String content) {
        JDialog dialog = new JDialog(this, title, true);
        dialog.setSize(900, 500);
        dialog.setLocationRelativeTo(this);
        
        JTextArea textArea = new JTextArea(content);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        dialog.add(scrollPane);
        dialog.setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(HospitalManagementSystem::new);
    }
}

// ==================== DATA MODELS ====================
class Patient {
    private String id;
    private String name;
    private String phone;
    private String email;
    private String address;
    
    public Patient(String id, String name, String phone, String email, String address) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }
    
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}

class Doctor {
    private String id;
    private String name;
    private String speciality;
    private String phone;
    private String availability;
    
    public Doctor(String id, String name, String speciality, String phone, String availability) {
        this.id = id;
        this.name = name;
        this.speciality = speciality;
        this.phone = phone;
        this.availability = availability;
    }
    
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpeciality() { return speciality; }
    public void setSpeciality(String speciality) { this.speciality = speciality; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }
}

class Appointment {
    private String id;
    private String patientId;
    private String doctorId;
    private String date;
    private String time;
    private String status;
    
    public Appointment(String id, String patientId, String doctorId, String date, String time, String status) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
        this.status = status;
    }
    
    public String getId() { return id; }
    public String getPatientId() { return patientId; }
    public String getDoctorId() { return doctorId; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
