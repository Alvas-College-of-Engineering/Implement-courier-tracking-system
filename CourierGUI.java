import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import utils.Validation;

public class CourierGUI extends JFrame {

    private TrackingService service;
    private JTextField senderField;
    private JTextField receiverField;
    private JTextField sourceField;
    private JTextField destField;
    private JLabel generatedIdLabel;
    private JTextField trackingIdField;
    private JTextArea trackDetailsArea;
    private DefaultTableModel courierTableModel;
    private JTable courierTable;
    private JTextField updateIdField;
    private JComboBox<String> statusCombo;
    private JTextArea reportArea;

    public CourierGUI() {
        service = new TrackingService();
        initializeGUI();
    }

    private void initializeGUI() {
        setTitle("Courier Tracking System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 760);
        setLocationRelativeTo(null);
        setResizable(false);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Register", createRegisterPanel());
        tabbedPane.addTab("Track", createTrackCourierPanel());
        tabbedPane.addTab("Couriers", createCourierListPanel());
        tabbedPane.addTab("Status", createUpdatePanel());
        tabbedPane.addTab("Reports", createReportsPanel());

        add(tabbedPane);
        setVisible(true);
    }

    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Register New Courier");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Sender Name:"), gbc);
        senderField = new JTextField(24);
        gbc.gridx = 1;
        panel.add(senderField, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Receiver Name:"), gbc);
        receiverField = new JTextField(24);
        gbc.gridx = 1;
        panel.add(receiverField, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        panel.add(new JLabel("Source Location:"), gbc);
        sourceField = new JTextField(24);
        gbc.gridx = 1;
        panel.add(sourceField, gbc);

        gbc.gridy = 4;
        gbc.gridx = 0;
        panel.add(new JLabel("Destination Location:"), gbc);
        destField = new JTextField(24);
        gbc.gridx = 1;
        panel.add(destField, gbc);

        gbc.gridy = 5;
        gbc.gridx = 0;
        JButton addButton = new JButton("Add Courier");
        addButton.setBackground(new Color(30, 144, 255));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.addActionListener(e -> addCourierAction());
        panel.add(addButton, gbc);

        generatedIdLabel = new JLabel("Tracking ID will be generated after registration.");
        gbc.gridx = 1;
        panel.add(generatedIdLabel, gbc);

        return panel;
    }

    private JPanel createTrackCourierPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.add(new JLabel("Tracking ID:"));
        trackingIdField = new JTextField(18);
        topPanel.add(trackingIdField);

        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(e -> trackCourierAction());
        topPanel.add(searchButton);

        trackDetailsArea = new JTextArea();
        trackDetailsArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        trackDetailsArea.setEditable(false);
        trackDetailsArea.setBackground(new Color(255, 255, 255));
        JScrollPane scrollPane = new JScrollPane(trackDetailsArea);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createCourierListPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton allButton = new JButton("All Couriers");
        JButton pendingButton = new JButton("Pending");
        JButton deliveredButton = new JButton("Delivered");

        allButton.addActionListener(e -> populateCourierTable(service.getAllCouriers()));
        pendingButton.addActionListener(e -> populateCourierTable(service.getPendingCouriers()));
        deliveredButton.addActionListener(e -> populateCourierTable(service.getDeliveredCouriers()));

        buttonPanel.add(allButton);
        buttonPanel.add(pendingButton);
        buttonPanel.add(deliveredButton);

        courierTableModel = new DefaultTableModel(
                new Object[]{"Tracking ID", "Sender", "Receiver", "Source", "Destination", "Location", "Status", "Progress"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        courierTable = new JTable(courierTableModel);
        courierTable.setRowHeight(24);
        courierTable.setAutoCreateRowSorter(true);
        JScrollPane tableScroll = new JScrollPane(courierTable);

        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(tableScroll, BorderLayout.CENTER);

        populateCourierTable(service.getAllCouriers());

        return panel;
    }

    private JPanel createUpdatePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 245, 245));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Update Courier Status");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        panel.add(new JLabel("Tracking ID:"), gbc);
        updateIdField = new JTextField(20);
        gbc.gridx = 1;
        panel.add(updateIdField, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("New Status:"), gbc);
        statusCombo = new JComboBox<>(new String[]{"Packed", "Shipped", "In Transit", "Out for Delivery", "Delivered"});
        gbc.gridx = 1;
        panel.add(statusCombo, gbc);

        JButton updateButton = new JButton("Update Status");
        updateButton.setBackground(new Color(60, 179, 113));
        updateButton.setForeground(Color.WHITE);
        updateButton.addActionListener(e -> updateStatusAction());
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(updateButton, gbc);

        return panel;
    }

    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton refreshButton = new JButton("Refresh Statistics");
        refreshButton.addActionListener(e -> refreshStatistics());

        reportArea = new JTextArea();
        reportArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        reportArea.setEditable(false);
        reportArea.setLineWrap(true);
        reportArea.setWrapStyleWord(true);

        panel.add(refreshButton, BorderLayout.NORTH);
        panel.add(new JScrollPane(reportArea), BorderLayout.CENTER);

        refreshStatistics();
        return panel;
    }

    private void addCourierAction() {
        String sender = senderField.getText().trim();
        String receiver = receiverField.getText().trim();
        String source = sourceField.getText().trim();
        String destination = destField.getText().trim();

        if (sender.isEmpty() || receiver.isEmpty() || source.isEmpty() || destination.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!Validation.isValidName(sender) || !Validation.isValidName(receiver)) {
            JOptionPane.showMessageDialog(this, "Sender and receiver names must contain only letters and spaces.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!Validation.isValidLocation(source) || !Validation.isValidLocation(destination)) {
            JOptionPane.showMessageDialog(this, "Source and destination must contain only letters and spaces.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String trackingId = service.generateTrackingId();
        Courier courier = new Courier(trackingId, sender, receiver, source, destination);
        service.addCourier(courier);

        generatedIdLabel.setText("Created Tracking ID: " + trackingId);
        JOptionPane.showMessageDialog(this, "Courier registered successfully!\nTracking ID: " + trackingId,
                "Success", JOptionPane.INFORMATION_MESSAGE);

        senderField.setText("");
        receiverField.setText("");
        sourceField.setText("");
        destField.setText("");
        populateCourierTable(service.getAllCouriers());
        refreshStatistics();
    }

    private void trackCourierAction() {
        String trackingId = trackingIdField.getText().trim().toUpperCase();
        if (trackingId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a tracking ID.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Courier courier = service.searchCourier(trackingId);
        if (courier == null) {
            trackDetailsArea.setText("Courier not found for ID: " + trackingId);
            return;
        }

        StringBuilder builder = new StringBuilder();
        builder.append("Tracking ID:   ").append(courier.getTrackingId()).append("\n");
        builder.append("Sender:        ").append(courier.getSenderName()).append("\n");
        builder.append("Receiver:      ").append(courier.getReceiverName()).append("\n");
        builder.append("Source:        ").append(courier.getSource()).append("\n");
        builder.append("Destination:   ").append(courier.getDestination()).append("\n");
        builder.append("Location:      ").append(courier.getCurrentLocation()).append("\n");
        builder.append("Status:        ").append(courier.getStatus()).append("\n");
        builder.append("Progress:      ").append(courier.getProgress()).append("%\n");

        trackDetailsArea.setText(builder.toString());
    }

    private void populateCourierTable(List<Courier> couriers) {
        courierTableModel.setRowCount(0);
        for (Courier courier : couriers) {
            courierTableModel.addRow(new Object[]{
                    courier.getTrackingId(),
                    courier.getSenderName(),
                    courier.getReceiverName(),
                    courier.getSource(),
                    courier.getDestination(),
                    courier.getCurrentLocation(),
                    courier.getStatus(),
                    courier.getProgress() + "%"
            });
        }
    }

    private void updateStatusAction() {
        String trackingId = updateIdField.getText().trim().toUpperCase();
        String status = (String) statusCombo.getSelectedItem();

        if (trackingId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a tracking ID to update.", "Validation Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Courier courier = service.searchCourier(trackingId);
        if (courier == null) {
            JOptionPane.showMessageDialog(this, "Courier not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int progress = Validation.getProgressByStatus(status);
        String location = StatusUpdater.getLocationByStatus(status, courier);
        service.updateCourierStatus(trackingId, status, location, progress);

        JOptionPane.showMessageDialog(this, "Status updated to " + status + " successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        populateCourierTable(service.getAllCouriers());
        refreshStatistics();
    }

    private void refreshStatistics() {
        reportArea.setText(service.getStatisticsSummary());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CourierGUI::new);
    }
}
