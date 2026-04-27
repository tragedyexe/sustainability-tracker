import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.TitledBorder;

public class MainDashboard extends JPanel implements ActivityDataManager.DataChangeListener {
    private App app;
    private JLabel scoreLabel;
    private JPanel recentActivityPanel;
    private ActivityDataManager dataManager;
    private JButton refreshButton; // Add refresh button reference
    
    public MainDashboard(App app) {
        this.app = app;
        this.dataManager = ActivityDataManager.getInstance();
        
        // Register as listener to receive updates
        dataManager.addDataChangeListener(this);
        
        setLayout(new BorderLayout());
        
        // 1. Top Navigation Bar
        JPanel navBar = createNavBar();
        
        // 2. Center Section
        JPanel mainSection = createMainSection();
        
        // 3. Right Sidebar
        JPanel sidebar = createSidebar();
        
        add(navBar, BorderLayout.NORTH);
        add(mainSection, BorderLayout.CENTER);
        add(sidebar, BorderLayout.EAST);
        
        // Initial display
        refreshDisplay();
    }
    
    private JPanel createNavBar() {
    // Change to a BorderLayout to separate Title/Nav from Logout
    JPanel navBar = new JPanel(new BorderLayout());
    navBar.setBackground(new Color(46, 139, 87));
    navBar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

    // Left side: Logo and Navigation
    JPanel leftNav = new JPanel(new FlowLayout(FlowLayout.LEFT));
    leftNav.setOpaque(false);
    leftNav.add(new JLabel("<html><b style='color:white; font-size:16px;'>🌿 EcoQuest</b></html>"));
    leftNav.add(new JButton("Dashboard"));
    leftNav.add(new JButton("Challenges"));
    
    // Add Refresh Button
    refreshButton = new JButton("🔄 Refresh");
    refreshButton.setBackground(Color.WHITE);
    refreshButton.setForeground(new Color(46, 139, 87));
    refreshButton.addActionListener(e -> refreshDisplay());
    leftNav.add(refreshButton);

    // Right side: Logout Button
    JButton logoutBtn = new JButton("Logout");
    logoutBtn.setBackground(new Color(220, 53, 69)); // Red color
    logoutBtn.setForeground(Color.WHITE);
    logoutBtn.setFocusPainted(false);
    logoutBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
    
    logoutBtn.addActionListener(e -> {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to logout?", 
            "Logout Confirmation", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            app.logout(); // Call the logout method in App
        }
    });

    navBar.add(leftNav, BorderLayout.WEST);
    navBar.add(logoutBtn, BorderLayout.EAST);

    return navBar;
}
    
    private JPanel createMainSection() {
        JPanel mainSection = new JPanel();
        mainSection.setLayout(new BoxLayout(mainSection, BoxLayout.Y_AXIS));
        mainSection.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Score Panel
        JPanel scorePanel = new JPanel();
        scorePanel.setBackground(new Color(76, 175, 80));
        scorePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        scorePanel.setMaximumSize(new Dimension(400, 100));
        scorePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        scoreLabel = new JLabel();
        scoreLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        scoreLabel.setForeground(Color.WHITE);
        scorePanel.add(scoreLabel);
        
        // Log Activity Button
        JButton logActivityBtn = new JButton("+ Log New Activity");
        logActivityBtn.setBackground(new Color(255, 140, 0));
        logActivityBtn.setForeground(Color.WHITE);
        logActivityBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        logActivityBtn.setFocusPainted(false);
        logActivityBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        logActivityBtn.setMaximumSize(new Dimension(200, 40));
        logActivityBtn.addActionListener(e -> {
            ActivityLogger logger = new ActivityLogger(app);
            logger.setVisible(true);
        });
        
        // Recent Activity Panel with its own refresh button
        JPanel recentHeaderPanel = new JPanel(new BorderLayout());
        
        JLabel recentTitle = new JLabel("Recent Activities");
        recentTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
        
        JButton refreshRecentBtn = new JButton("🔄 Refresh");
        refreshRecentBtn.setFont(new Font("SansSerif", Font.PLAIN, 11));
        refreshRecentBtn.setPreferredSize(new Dimension(80, 25));
        refreshRecentBtn.addActionListener(e -> {
            refreshDisplay();
            // Show feedback
            JOptionPane.showMessageDialog(this, 
                "Activities refreshed!\nTotal: " + dataManager.getActivityCount() + " activities",
                "Refreshed", 
                JOptionPane.INFORMATION_MESSAGE);
        });
        
        recentHeaderPanel.add(recentTitle, BorderLayout.WEST);
        recentHeaderPanel.add(refreshRecentBtn, BorderLayout.EAST);
        
        recentActivityPanel = new JPanel();
        recentActivityPanel.setLayout(new BoxLayout(recentActivityPanel, BoxLayout.Y_AXIS));
        recentActivityPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            "",
            TitledBorder.DEFAULT_JUSTIFICATION,
            TitledBorder.DEFAULT_POSITION,
            new Font("SansSerif", Font.PLAIN, 12),
            new Color(76, 175, 80)
        ));
        recentActivityPanel.setBackground(Color.WHITE);
        recentActivityPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        mainSection.add(scorePanel);
        mainSection.add(Box.createRigidArea(new Dimension(0, 20)));
        mainSection.add(logActivityBtn);
        mainSection.add(Box.createRigidArea(new Dimension(0, 30)));
        mainSection.add(recentHeaderPanel);
        mainSection.add(Box.createRigidArea(new Dimension(0, 5)));
        mainSection.add(recentActivityPanel);
        
        return mainSection;
    }
    
    private JPanel createSidebar() {
    JPanel sidebar = new JPanel();
    sidebar.setPreferredSize(new Dimension(220, 0));
    sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

    // Leaderboard header
    JPanel leaderboardHeader = new JPanel(new BorderLayout());
    JLabel leaderboardTitle = new JLabel("🏆 Top 5 Ranking");
    leaderboardTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
    
    JButton refreshLeaderboardBtn = new JButton("🔄");
    refreshLeaderboardBtn.addActionListener(e -> refreshDisplay());
    
    leaderboardHeader.add(leaderboardTitle, BorderLayout.WEST);
    leaderboardHeader.add(refreshLeaderboardBtn, BorderLayout.EAST);

    // Leaderboard Panel
    JPanel leaderboardPanel = new JPanel();
    leaderboardPanel.setLayout(new BoxLayout(leaderboardPanel, BoxLayout.Y_AXIS));
    leaderboardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    // --- DYNAMIC RANKING LOGIC ---
    // 1. Load users from persistent storage
    java.util.List<User> allUsers = FileManager.loadUsers();

    // 2. Sort users by score (descending)
    allUsers.sort((u1, u2) -> Integer.compare(u2.getEcoScore(), u1.getEcoScore()));

    // 3. Display the Top 5
    int displayCount = Math.min(5, allUsers.size());
    for (int i = 0; i < displayCount; i++) {
        User u = allUsers.get(i);
        String rankText = (i + 1) + ". " + (i < 2 ? "🌟 " : "💪 ") + u.getUsername() + " - " + u.getEcoScore() + " pts";
        leaderboardPanel.add(new JLabel(rankText));
        leaderboardPanel.add(Box.createRigidArea(new Dimension(0, 5)));
    }
    // ----------------------------

    // Your Rank Section
    JPanel yourRankPanel = new JPanel(new BorderLayout());
    yourRankPanel.setBackground(new Color(240, 255, 240));
    
    JLabel yourRankLabel = new JLabel("Your Rank");
    
    // Find current user's rank
    String rankValue = "not tracked yet";
    User current = app.getCurrentUser();
    if (current != null) {
        for (int i = 0; i < allUsers.size(); i++) {
            if (allUsers.get(i).getUsername().equals(current.getUsername())) {
                rankValue = "#" + (i + 1);
                break;
            }
        }
    }
    
    JLabel rankValueLabel = new JLabel(rankValue);
    rankValueLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
    rankValueLabel.setForeground(new Color(76, 175, 80));

    yourRankPanel.add(yourRankLabel, BorderLayout.WEST);
    yourRankPanel.add(rankValueLabel, BorderLayout.EAST);

    sidebar.add(leaderboardHeader);
    sidebar.add(Box.createRigidArea(new Dimension(0, 10)));
    sidebar.add(leaderboardPanel);
    sidebar.add(Box.createRigidArea(new Dimension(0, 20)));
    sidebar.add(yourRankPanel);

    return sidebar;
}
    
    // Called automatically when data changes
    // 1. This method is called by the DataManager automatically
   @Override
    public void onDataChanged() {
    // This ensures the update runs on the Event Dispatch Thread (EDT)
    SwingUtilities.invokeLater(() -> {
        System.out.println("📢 Update signal received in Dashboard");
        refreshDisplay(); // This updates the score and activity list
    });
}
    
    
    
    // Manual refresh method
    private void refreshDisplay() {
        System.out.println("🔄 Refreshing dashboard display...");
        
        // Update score
        int currentScore = dataManager.getTotalScore();
        scoreLabel.setText("Your Eco-Score: " + currentScore);
        
        // Update recent activities
        updateRecentActivitiesDisplay();
        
        // Show refresh notification (optional - can be commented out)
        // JOptionPane.showMessageDialog(this, 
        //     "Dashboard refreshed!\nTotal Activities: " + dataManager.getActivityCount(),
        //     "Refresh Complete", 
        //     JOptionPane.INFORMATION_MESSAGE);
        
        // Revalidate UI
        revalidate();
        repaint();
        
        System.out.println("✅ Display refreshed. Total activities: " + dataManager.getActivityCount());
    }
    
    private void updateRecentActivitiesDisplay() {
        recentActivityPanel.removeAll();
        
        ArrayList<ActivityDataManager.ActivityEntry> activities = dataManager.getRecentActivities(5);
        
        if (activities.isEmpty()) {
            JLabel emptyLabel = new JLabel("  No activities logged yet. Click the button above to start!");
            emptyLabel.setForeground(Color.GRAY);
            emptyLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            recentActivityPanel.add(emptyLabel);
        } else {
            for (ActivityDataManager.ActivityEntry entry : activities) {
                JPanel activityPanel = createActivityPanel(entry);
                activityPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
                recentActivityPanel.add(activityPanel);
                recentActivityPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            }
            
            // Add "View All" button
            int totalCount = dataManager.getActivityCount();
            JButton viewAllBtn = new JButton("View All Activities (" + totalCount + ")");
            viewAllBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
            viewAllBtn.addActionListener(e -> showAllActivities());
            recentActivityPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            recentActivityPanel.add(viewAllBtn);
            
            // Add last updated timestamp
            JLabel lastUpdatedLabel = new JLabel("  Last updated: " + 
                java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss")));
            lastUpdatedLabel.setFont(new Font("SansSerif", Font.ITALIC, 9));
            lastUpdatedLabel.setForeground(Color.GRAY);
            lastUpdatedLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            recentActivityPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            recentActivityPanel.add(lastUpdatedLabel);
        }
        
        recentActivityPanel.revalidate();
        recentActivityPanel.repaint();
    }
    
    private JPanel createActivityPanel(ActivityDataManager.ActivityEntry entry) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        panel.setMaximumSize(new Dimension(500, 60));
        
        JLabel nameLabel = new JLabel("🌱 " + entry.getActivityName());
        nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        
        JLabel pointsLabel = new JLabel("+" + entry.getPoints() + " pts");
        pointsLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        pointsLabel.setForeground(new Color(76, 175, 80));
        
        JLabel timeLabel = new JLabel(entry.getTimeOnly());
        timeLabel.setFont(new Font("SansSerif", Font.PLAIN, 10));
        timeLabel.setForeground(Color.GRAY);
        
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setOpaque(false);
        rightPanel.add(pointsLabel, BorderLayout.NORTH);
        rightPanel.add(timeLabel, BorderLayout.SOUTH);
        
        panel.add(nameLabel, BorderLayout.CENTER);
        panel.add(rightPanel, BorderLayout.EAST);
        
        return panel;
    }
    
    private void showAllActivities() {
        JDialog historyDialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Activity History", true);
        historyDialog.setSize(500, 400);
        historyDialog.setLocationRelativeTo(this);
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel headerPanel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel("Your Complete Activity History");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        JButton refreshHistoryBtn = new JButton("🔄 Refresh");
        refreshHistoryBtn.addActionListener(e -> {
            // Refresh the history display
            refreshHistoryDialog(historyDialog);
        });
        
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        headerPanel.add(refreshHistoryBtn, BorderLayout.EAST);
        
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(listPanel);
        
        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> historyDialog.dispose());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        historyDialog.add(mainPanel);
        
        // Store components for refresh
        historyDialog.putClientProperty("listPanel", listPanel);
        historyDialog.putClientProperty("scrollPane", scrollPane);
        
        refreshHistoryDialog(historyDialog);
        
        historyDialog.setVisible(true);
    }
    
    private void refreshHistoryDialog(JDialog dialog) {
        JPanel listPanel = (JPanel) dialog.getClientProperty("listPanel");
        if (listPanel == null) return;
        
        listPanel.removeAll();
        
        ArrayList<ActivityDataManager.ActivityEntry> allActivities = dataManager.getAllActivities();
        int totalPoints = 0;
        
        for (int i = 0; i < allActivities.size(); i++) {
            ActivityDataManager.ActivityEntry entry = allActivities.get(i);
            totalPoints += entry.getPoints();
            JPanel entryPanel = createHistoryEntryPanel(entry, i + 1);
            listPanel.add(entryPanel);
            listPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        }
        
        // Add summary at the bottom
        JPanel summaryPanel = new JPanel();
        summaryPanel.setBackground(new Color(240, 255, 240));
        summaryPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel summaryLabel = new JLabel("Total Activities: " + allActivities.size() + 
                                         " | Total Points: " + totalPoints +
                                         " | Current Score: " + dataManager.getTotalScore());
        summaryLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        summaryPanel.add(summaryLabel);
        
        listPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        listPanel.add(summaryPanel);
        
        listPanel.revalidate();
        listPanel.repaint();
    }
    
    private JPanel createHistoryEntryPanel(ActivityDataManager.ActivityEntry entry, int index) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230)));
        panel.setBackground(Color.WHITE);
        
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setOpaque(false);
        
        JLabel numberLabel = new JLabel(index + ".");
        numberLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        numberLabel.setPreferredSize(new Dimension(30, 20));
        
        JLabel nameLabel = new JLabel(" 🌱 " + entry.getActivityName());
        nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        
        JLabel dateLabel = new JLabel("  " + entry.getFormattedTimestamp());
        dateLabel.setFont(new Font("SansSerif", Font.PLAIN, 10));
        dateLabel.setForeground(Color.GRAY);
        
        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.setOpaque(false);
        textPanel.add(nameLabel, BorderLayout.NORTH);
        textPanel.add(dateLabel, BorderLayout.SOUTH);
        
        leftPanel.add(numberLabel, BorderLayout.WEST);
        leftPanel.add(textPanel, BorderLayout.CENTER);
        
        JLabel pointsLabel = new JLabel("+" + entry.getPoints() + " pts");
        pointsLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        pointsLabel.setForeground(new Color(76, 175, 80));
        pointsLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        
        panel.add(leftPanel, BorderLayout.CENTER);
        panel.add(pointsLabel, BorderLayout.EAST);
        
        return panel;
    }
}