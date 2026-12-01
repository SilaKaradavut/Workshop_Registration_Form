/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package workshopregistrationform;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class WorkshopRegistrationForm extends JFrame {

    private final JTextField nameField;
    private final JComboBox<String> workshopCombo;
    private final JRadioButton morningRadio;
    private final JRadioButton afternoonRadio;
    private final ButtonGroup sessionGroup;
    private final JCheckBox materialsCheckBox;
    private final JLabel totalFeeLabel;
    private final JLabel warningLabel;
    private final JTextArea summaryArea;
    private final JButton confirmButton;
    private final JButton clearButton;

    public WorkshopRegistrationForm() {
        super("Workshop Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 420);
        setMinimumSize(new Dimension(760, 380));
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel formContainer = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formContainer.add(createBoldLabel("Participant name"), gbc);

        nameField = new JTextField(16);
        gbc.gridy = 1;
        formContainer.add(nameField, gbc);

        gbc.gridy = 2;
        formContainer.add(createBoldLabel("Workshop"), gbc);

        String[] workshops = {"", "Robotics", "Design", "Coding"};
        workshopCombo = new JComboBox<>(workshops);
        workshopCombo.setSelectedIndex(0); // Başlangıçta seçim yok
        gbc.gridy = 3;
        formContainer.add(workshopCombo, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        formContainer.add(createBoldLabel("Session"), gbc);

        JPanel sessionPanel = new JPanel();
        morningRadio = new JRadioButton("Morning");
        afternoonRadio = new JRadioButton("Afternoon");
        sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(afternoonRadio);
        sessionPanel.add(morningRadio);
        sessionPanel.add(afternoonRadio);
        gbc.gridy = 1;
        formContainer.add(sessionPanel, gbc);

        gbc.gridy = 2;
        formContainer.add(createBoldLabel("Optional materials"), gbc);

        materialsCheckBox = new JCheckBox("Materials kit (+30 TL)");
        gbc.gridy = 3;
        formContainer.add(materialsCheckBox, gbc);

        JPanel feePanel = new JPanel();
        feePanel.add(createBoldLabel("Total fee"));
        totalFeeLabel = new JLabel("0 TL");
        totalFeeLabel.setFont(totalFeeLabel.getFont().deriveFont(Font.BOLD, 14f));
        feePanel.add(totalFeeLabel);
        gbc.gridy = 4;
        formContainer.add(feePanel, gbc);

        JPanel buttonPanel = new JPanel();
        confirmButton = new JButton("Confirm");
        clearButton = new JButton("Clear");
        buttonPanel.add(confirmButton);
        buttonPanel.add(clearButton);
        gbc.gridy = 5;
        formContainer.add(buttonPanel, gbc);

        JPanel summaryPanel = new JPanel(new BorderLayout(5, 5));
        summaryPanel.setPreferredSize(new Dimension(260, 0));
        summaryPanel.add(createBoldLabel("Registration summary"), BorderLayout.NORTH);

        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        summaryArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        summaryPanel.add(new JScrollPane(summaryArea), BorderLayout.CENTER);

        warningLabel = new JLabel(" ");
        warningLabel.setForeground(new Color(180, 0, 0));
        warningLabel.setFont(warningLabel.getFont().deriveFont(Font.BOLD));

        mainPanel.add(formContainer, BorderLayout.CENTER);
        mainPanel.add(summaryPanel, BorderLayout.EAST);
        mainPanel.add(warningLabel, BorderLayout.SOUTH);

        add(mainPanel);

        ActionListener feeUpdater = e -> updateTotalFee();
        workshopCombo.addActionListener(feeUpdater);
        materialsCheckBox.addActionListener(feeUpdater);

        confirmButton.addActionListener(e -> handleConfirm());
        clearButton.addActionListener(e -> handleClear());

        updateTotalFee();
    }

    private JLabel createBoldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.BOLD));
        return label;
    }

    private int calculateTotalFee() {
        String selectedWorkshop = (String) workshopCombo.getSelectedItem();
        if (selectedWorkshop == null || selectedWorkshop.isEmpty()) {
            return 0;
        }

        int baseFee;
        switch (selectedWorkshop) {
            case "Robotics":
                baseFee = 150;
                break;
            case "Design":
                baseFee = 100;
                break;
            case "Coding":
                baseFee = 120;
                break;
            default:
                baseFee = 0;
                break;
        }

        if (materialsCheckBox.isSelected()) {
            baseFee += 30;
        }
        return baseFee;
    }

    private void updateTotalFee() {
        totalFeeLabel.setText(calculateTotalFee() + " TL");
    }

    private void handleConfirm() {
        String name = nameField.getText().trim();
        String workshop = (String) workshopCombo.getSelectedItem();
        boolean hasWorkshop = workshop != null && !workshop.isEmpty();
        boolean hasSession = morningRadio.isSelected() || afternoonRadio.isSelected();

        if (name.isEmpty()) {
            warningLabel.setText("Enter participant name.");
            return;
        }
        if (!hasWorkshop) {
            warningLabel.setText("Select a workshop.");
            return;
        }
        if (!hasSession) {
            warningLabel.setText("Select a session.");
            return;
        }

        warningLabel.setText(" ");
        String session = morningRadio.isSelected() ? "Morning" : "Afternoon";
        String kitChoice = materialsCheckBox.isSelected() ? "Yes" : "No";
        int totalFee = calculateTotalFee();

        String summary = "Name: " + name + "\n"
                + "Workshop: " + workshop + "\n"
                + "Session: " + session + "\n"
                + "Materials kit: " + kitChoice + "\n"
                + "Total fee: " + totalFee + " TL";

        summaryArea.setText(summary);
    }

    private void handleClear() {
        nameField.setText("");
        workshopCombo.setSelectedIndex(0);
        sessionGroup.clearSelection();
        materialsCheckBox.setSelected(false);
        warningLabel.setText(" ");
        summaryArea.setText("");
        updateTotalFee();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            WorkshopRegistrationForm form = new WorkshopRegistrationForm();
            form.setVisible(true);
        });
    }
}