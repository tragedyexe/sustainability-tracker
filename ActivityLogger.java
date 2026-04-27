import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;

public class ActivityLogger extends JDialog {
    private App app;
    private ActivityDataManager dataManager;
    private JTabbedPane tabbedPane;
    private JTextField customActivityField;
    private JSpinner customPointsSpinner;
    private DefaultListModel<String> activityListModel;
    private JList<String> activityList;
    
    private String[][] activities = {
        {"♻️ Recycled plastic bottles", "50"},
        {"🛍️ Used reusable shopping bag", "30"},
        {"🚌 Took public transportation", "40"},
        {"🌱 Composted food waste", "35"},
        {"🌳 Planted a tree", "100"},
        {"💡 Saved electricity", "25"},
        {"💧 Saved water", "20"},
        {"🥤 Used reusable water bottle", "15"},
        {"🥬 Bought local produce", "45"},
        {"🎁 Donated to environmental cause", "80"},
        {"🧹 Participated in community cleanup", "70"},
        {"🚲 Biked instead of driving", "55"},
        {"📚 Learned about environment", "10"},
        {"🔌 Unplugged unused devices", "15"},
        {"📰 Switched to digital bills", "10"}
    };
    
    public ActivityLogger(App app) {
        this.app = app;
        this.dataManager = ActivityDataManager.getInstance();
        setTitle("Log Eco Activity");
        setModal(true);
        setSize(450, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(46, 139, 87));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("🌿 Log Your Eco-Friendly Activity");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        
        // Tabs
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Quick Select", createQuickSelectPanel());
        tabbedPane.addTab("Custom Activity", createCustomActivityPanel());
        tabbedPane.addTab("Statistics", createStatisticsPanel());
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton logButton = new JButton("Log Selected Activity");
        logButton.setBackground(new Color(76, 175, 80));
        logButton.setForeground(Color.WHITE);
        logButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        logButton.addActionListener(e -> logSelectedActivity());
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        
        buttonPanel.add(logButton);
        buttonPanel.add(cancelButton);
        
        add(headerPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        getContentPane().setBackground(Color.WHITE);
    }
    
    private JPanel createQuickSelectPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel instructionLabel = new JLabel("Select an activity from the list below:");
        instructionLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        
        activityListModel = new DefaultListModel<>();
        for (String[] activity : activities) {
            activityListModel.addElement(activity[0] + " - " + activity[1] + " points");
        }
        
        activityList = new JList<>(activityListModel);
        activityList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        activityList.setFont(new Font("SansSerif", Font.PLAIN, 13));
        activityList.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        
        JScrollPane scrollPane = new JScrollPane(activityList);
        scrollPane.setPreferredSize(new Dimension(380, 300));
        
        JPanel tipPanel = new JPanel();
        tipPanel.setBackground(new Color(255, 243, 224));
        tipPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JLabel tipLabel = new JLabel("💡 Tip: You can also create custom activities in the next tab!");
        tipLabel.setFont(new Font("SansSerif", Font.ITALIC, 11));
        tipPanel.add(tipLabel);
        
        panel.add(instructionLabel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(tipPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createCustomActivityPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel nameLabel = new JLabel("Activity Name:");
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        panel.add(nameLabel, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        customActivityField = new JTextField(20);
        customActivityField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        panel.add(customActivityField, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        JLabel pointsLabel = new JLabel("Points:");
        pointsLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        panel.add(pointsLabel, gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        customPointsSpinner = new JSpinner(new SpinnerNumberModel(25, 1, 500, 5));
        panel.add(customPointsSpinner, gbc);
        
        // Example activities
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        JPanel examplePanel = new JPanel();
        examplePanel.setBorder(BorderFactory.createTitledBorder("Example Ideas"));
        examplePanel.setLayout(new BoxLayout(examplePanel, BoxLayout.Y_AXIS));
        
        String[] examples = {
            "🌱 Started a home garden - 40 pts",
            "📝 Signed environmental petition - 20 pts",
            "♻️ Hosted recycling workshop - 60 pts",
            "💡 Installed LED lights - 30 pts"
        };
        
        for (String example : examples) {
            JLabel exampleLabel = new JLabel(example);
            exampleLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
            examplePanel.add(exampleLabel);
        }
        
        panel.add(examplePanel, gbc);
        
        return panel;
    }
    
    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        int totalActivities = dataManager.getActivityCount();
        int totalPoints = dataManager.getTotalPoints();
        int currentScore = dataManager.getTotalScore();
        
        JLabel statsTitle = new JLabel("Your Eco Statistics");
        statsTitle.setFont(new Font("SansSerif", Font.BOLD, 16));
        statsTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel statsPanel = new JPanel(new GridLayout(0, 1, 10, 10));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Current Stats"));
        
        statsPanel.add(new JLabel("📊 Total Activities: " + totalActivities));
        statsPanel.add(new JLabel("⭐ Total Points Earned: " + totalPoints));
        statsPanel.add(new JLabel("🏆 Current Eco-Score: " + currentScore));
        
        if (totalActivities > 0) {
            double avgPoints = (double) totalPoints / totalActivities;
            statsPanel.add(new JLabel("📈 Average Points/Activity: " + String.format("%.1f", avgPoints)));
        }
        
        JLabel tipLabel = new JLabel("💪 Keep going! Every activity helps the planet!");
        tipLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));
        tipLabel.setForeground(new Color(76, 175, 80));
        tipLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(statsTitle);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(statsPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(tipLabel);
        
        return panel;
    }
    
    private void logSelectedActivity() {
    String activityName = "";
    int points = 0;
    
    // NO MORE getComponent(1)! Access the field directly.
    int selectedTab = tabbedPane.getSelectedIndex(); 
    
    if (selectedTab == 0) { 
        String selected = activityList.getSelectedValue();
        if (selected == null) {
            // ... error message ...
            return;
        }
        
        try {
            int dashIndex = selected.lastIndexOf(" - ");
            int spaceIndex = selected.lastIndexOf(" points");
            activityName = selected.substring(0, dashIndex);
            points = Integer.parseInt(selected.substring(dashIndex + 3, spaceIndex));
        } catch (Exception e) {
            System.err.println("Error parsing activity string: " + e.getMessage());
            return;
        }
    
            
        } else if (selectedTab == 1) { // Custom Activity tab
            activityName = customActivityField.getText().trim();
            if (activityName.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Please enter an activity name!", 
                    "Missing Activity", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            points = (Integer) customPointsSpinner.getValue();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Please select an activity from Quick Select or Custom Activity tab!", 
                "Select Activity", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        // Store the activity using DataManager
        dataManager.addActivity(activityName, points);
        
        // Show success message
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        String message = String.format(
            "<html><div style='text-align: center;'>" +
            "<h3>✅ Activity Logged!</h3>" +
            "<p><b>%s</b><br/>" +
            "Earned: <font color='green'><b>+%d points</b></font><br/>" +
            "Time: %s</p>" +
            "<p>Keep up the great work! 🌍</p></div></html>",
            activityName, points, timestamp
        );
        
        JOptionPane.showMessageDialog(this, message, "Success!", JOptionPane.INFORMATION_MESSAGE);
        
        // Close the dialog
        dispose();
    }
}