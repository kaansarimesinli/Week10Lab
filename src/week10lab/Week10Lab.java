package week10lab;

import javax.swing.*;
import java.awt.*;

public class Week10Lab {

    private static int tempWorkshopFee = 0;
    private static int tempMaterialsKitFee = 0;
    private static int total = 0;
    private static String materialsIsSelected;
    
    public static void main(String[] args) {
        JFrame f = new JFrame("Workshop Registration");
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel participantLabel = new JLabel("Participant Name");
        participantLabel.setFont(new Font("Arial", Font.BOLD, 16));
        JTextField participantField = new JTextField(30);
        participantField.setMaximumSize(new Dimension(250, 30));
        
        JLabel workshopLabel = new JLabel("Workshop");
        workshopLabel.setFont(new Font("Arial", Font.BOLD, 16));
        String[] workshops = {"Robotics - 150 TL", "Design - 100 TL" , "Coding - 120 TL"};
        JComboBox workshopComboBox = new JComboBox(workshops);
        workshopComboBox.setMaximumSize(new Dimension(250, 30));
        
        JLabel sessionLabel = new JLabel("Session");
        sessionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        JRadioButton morning = new JRadioButton("Morning");
        JRadioButton afternoon = new JRadioButton("Afternoon");
        ButtonGroup sessionGroup = new ButtonGroup();
        sessionGroup.add(morning); sessionGroup.add(afternoon);
        
        JLabel optionalLabel = new JLabel("Optional Materials");
        optionalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        JCheckBox materialsKit = new JCheckBox("Materials Kit(+30 TL)");
        
        JLabel totalFee = new JLabel("Total Fee: 0 TL");
        totalFee.setFont(new Font("Arial", Font.BOLD, 16));
        JButton confirm = new JButton("Confirm"); confirm.setBackground(Color.BLACK); confirm.setForeground(Color.WHITE);
        JButton clear = new JButton("Clear");
        
        JLabel registrationLabel = new JLabel("Registration Summary");
        registrationLabel.setFont(new Font("Arial", Font.BOLD, 15));
        JTextArea registrationArea = new JTextArea();
        registrationArea.setMaximumSize(new Dimension(400, 320));
        
        JLabel fieldWarning = new JLabel(" "); fieldWarning.setForeground(Color.RED);
        JLabel sessionWarning = new JLabel(" "); sessionWarning.setForeground(Color.RED);
        
        workshopComboBox.addActionListener(e -> {
            switch (workshopComboBox.getSelectedIndex()) {
                case 0 -> tempWorkshopFee = 150;
                case 1 -> tempWorkshopFee = 100;
                case 2 -> tempWorkshopFee = 120;
            }
            total = tempWorkshopFee + tempMaterialsKitFee;
            totalFee.setText("Total Fee: " + total + " TL");
        });
        
        materialsKit.addActionListener(e -> {
            if(materialsKit.isSelected()) {
                tempMaterialsKitFee = 30;
                materialsIsSelected = "Yes";
            }else {
                materialsIsSelected = "No";
                tempMaterialsKitFee = 0;
            }
            total = tempWorkshopFee + tempMaterialsKitFee;
            totalFee.setText("Total Fee: " + total + " TL");
        });
        
        confirm.addActionListener(e -> {
            
            if(participantField.getText().isEmpty() && !(morning.isSelected() || afternoon.isSelected())) {
                fieldWarning.setText("Please enter a name!");
                sessionWarning.setText("Select a session!");
                return;
            }else if(participantField.getText().isEmpty()){
                fieldWarning.setText("Please enter a name!");
                sessionWarning.setText("");
                return;
            }else if(!(morning.isSelected() || afternoon.isSelected())) {
                sessionWarning.setText("Select a session!");
                fieldWarning.setText("");
                return;
            }else {
                fieldWarning.setText("");
                sessionWarning.setText("");
            }

            String session;
            
            if(morning.isSelected()) {
                session = "Morning";
            }else {
                session = "Afternoon";
            }
            
            switch (workshopComboBox.getSelectedIndex()) {
                case 0 -> tempWorkshopFee = 150;
                case 1 -> tempWorkshopFee = 100;
                case 2 -> tempWorkshopFee = 120;
            }
            
            total = tempWorkshopFee + tempMaterialsKitFee;
            totalFee.setText("Total Fee: " + total + " TL");
            
            registrationArea.setText("");
            registrationArea.append("Name: " + participantField.getText() + "\n");
            registrationArea.append("Workshop: " + workshops[workshopComboBox.getSelectedIndex()] + "\n");
            registrationArea.append("Session: " + session + "\n");
            registrationArea.append("Materials Kit: " + materialsIsSelected + "\n");
            registrationArea.append("Total Fee: " + total);
        });
        
        clear.addActionListener(e -> {
            participantField.setText("");
            registrationArea.setText("");
            sessionGroup.clearSelection();
            fieldWarning.setText(" ");
            sessionWarning.setText(" ");
        });
        
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS)); leftPanel.setAlignmentX(0);
        participantLabel.setAlignmentX(0); participantField.setAlignmentX(0);
        workshopLabel.setAlignmentX(0); workshopComboBox.setAlignmentX(0);
        
        JPanel warningPanel = new JPanel();
        warningPanel.setLayout(new BoxLayout(warningPanel, BoxLayout.Y_AXIS)); warningPanel.setAlignmentX(0);
        
        warningPanel.add(fieldWarning); warningPanel.add(sessionWarning);
        
        leftPanel.add(participantLabel); leftPanel.add(participantField);
        leftPanel.add(Box.createVerticalStrut(15));
        leftPanel.add(workshopLabel); leftPanel.add(workshopComboBox);
        leftPanel.add(Box.createVerticalStrut(150));
        leftPanel.add(warningPanel);
        
        JPanel middlePanel = new JPanel();
        middlePanel.setLayout(new BoxLayout(middlePanel, BoxLayout.Y_AXIS)); middlePanel.setAlignmentX(0);
        sessionLabel.setAlignmentX(0); morning.setAlignmentX(0); afternoon.setAlignmentX(0);
        optionalLabel.setAlignmentX(0); materialsKit.setAlignmentX(0);
        totalFee.setAlignmentX(0);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT)); buttonPanel.setAlignmentX(0);
        buttonPanel.add(confirm); buttonPanel.add(clear);
        
        middlePanel.add(sessionLabel); middlePanel.add(morning); middlePanel.add(afternoon);
        middlePanel.add(optionalLabel); middlePanel.add(materialsKit);
        middlePanel.add(Box.createVerticalStrut(100));
        middlePanel.add(totalFee);
        middlePanel.add(buttonPanel);
        
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS)); rightPanel.setAlignmentX(0);
        registrationLabel.setAlignmentX(0); registrationArea.setAlignmentX(0);
        
        rightPanel.add(registrationLabel); rightPanel.add(registrationArea);
        
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(middlePanel, BorderLayout.CENTER);
        mainPanel.add(rightPanel, BorderLayout.EAST);
        
        f.add(mainPanel);
        f.setSize(800, 450);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setResizable(false);
        f.setVisible(true);
        
    }

}
