
import javax.swing.*;
import java.awt.*;

public class AdminDashboardFrame extends JFrame {

    // EVENTIFY LOGIN PAGE MATCHING THEME
    private final Color BG = new Color(10, 8, 13);
    private final Color SIDEBAR = new Color(16, 11, 17);
    private final Color PANEL = new Color(25, 17, 25);
    private final Color RED = new Color(205, 20, 55);
    private final Color BRIGHT_RED = new Color(255, 55, 80);
    private final Color WHITE = new Color(250, 245, 247);
    private final Color MUTED = new Color(180, 170, 180);
    private final Color BORDER = new Color(95, 25, 45);

    private StatisticsService stats = new StatisticsService();

    private JLabel eventValue;
    private JLabel studentValue;
    private JLabel registrationValue;

    public AdminDashboardFrame() {

        setTitle("EVENTIFY | Admin Dashboard");
        setSize(1200, 780);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ================= SIDEBAR =================

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(SIDEBAR);
        sidebar.setPreferredSize(new Dimension(245, 750));
        sidebar.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER),
                BorderFactory.createEmptyBorder(25, 15, 20, 15)
            )
        );

        JLabel logo = new JLabel("EVENTIFY");
        logo.setFont(new Font("Arial", Font.BOLD, 29));
        logo.setForeground(WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel adminTag = new JLabel("ADMIN CONTROL PANEL");
        adminTag.setFont(new Font("Arial", Font.BOLD, 10));
        adminTag.setForeground(BRIGHT_RED);
        adminTag.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(adminTag);
        sidebar.add(Box.createVerticalStrut(35));

        addSidebarHeading(sidebar, "MAIN MENU");

        JButton dashboardBtn = menuButton("Dashboard");
        JButton addBtn = menuButton("Add Event");
        JButton eventsBtn = menuButton("View Events");
        JButton updateBtn = menuButton("Update Event");
        JButton deleteBtn = menuButton("Delete Event");

        sidebar.add(dashboardBtn);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(addBtn);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(eventsBtn);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(updateBtn);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(deleteBtn);

        sidebar.add(Box.createVerticalStrut(25));

        addSidebarHeading(sidebar, "MANAGEMENT");

        JButton studentsBtn = menuButton("View Students");
        JButton registrationsBtn = menuButton("Registrations");
        JButton statisticsBtn = menuButton("Statistics");

        sidebar.add(studentsBtn);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(registrationsBtn);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(statisticsBtn);

        sidebar.add(Box.createVerticalGlue());

        JButton logoutBtn = menuButton("Logout");
        logoutBtn.setForeground(new Color(255, 100, 120));

        sidebar.add(logoutBtn);

        // ================= MAIN PANEL =================

        JPanel main = new JPanel(new BorderLayout(20, 25));
        main.setBackground(BG);
        main.setBorder(
            BorderFactory.createEmptyBorder(28, 30, 25, 30)
        );

        // ================= HEADER =================

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(
            new BoxLayout(headingPanel, BoxLayout.Y_AXIS)
        );

        JLabel heading = new JLabel("Admin Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 29));
        heading.setForeground(WHITE);

        JLabel subtitle = new JLabel(
            "Manage your college events and student activities."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(7));
        headingPanel.add(subtitle);

        JPanel headerRight = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 5)
        );
        headerRight.setOpaque(false);

        JLabel adminLabel = new JLabel("ADMIN");
        adminLabel.setFont(new Font("Arial", Font.BOLD, 12));
        adminLabel.setForeground(BRIGHT_RED);

        JButton refreshBtn = styledButton("REFRESH", RED);

        refreshBtn.addActionListener(e -> loadStatistics());

        headerRight.add(adminLabel);
        headerRight.add(refreshBtn);

        header.add(headingPanel, BorderLayout.WEST);
        header.add(headerRight, BorderLayout.EAST);

        // ================= WELCOME BANNER =================

        JPanel welcomePanel = new JPanel(new BorderLayout()) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(25, 8, 16),
                    getWidth(), getHeight(), new Color(105, 8, 30)
                );

                g2.setPaint(gradient);

                g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 22, 22
                );

                g2.setColor(new Color(255, 40, 75, 100));
                g2.setStroke(new BasicStroke(1.2f));

                g2.drawRoundRect(
                    1, 1, getWidth() - 3, getHeight() - 3, 22, 22
                );

                g2.dispose();

                super.paintComponent(g);
            }

            {
                setOpaque(false);
            }
        };

        welcomePanel.setBorder(
            BorderFactory.createEmptyBorder(23, 25, 23, 25)
        );

        JPanel welcomeText = new JPanel();
        welcomeText.setOpaque(false);
        welcomeText.setLayout(
            new BoxLayout(welcomeText, BoxLayout.Y_AXIS)
        );

        JLabel welcome = new JLabel("Welcome Back, Admin!");
        welcome.setFont(new Font("Arial", Font.BOLD, 25));
        welcome.setForeground(WHITE);

        JLabel welcomeSubtitle = new JLabel(
            "Take control of your campus events from one place."
        );
        welcomeSubtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        welcomeSubtitle.setForeground(new Color(255, 215, 225));

        welcomeText.add(welcome);
        welcomeText.add(Box.createVerticalStrut(8));
        welcomeText.add(welcomeSubtitle);

        JLabel welcomeIcon = new JLabel("✦");
        welcomeIcon.setFont(new Font("Arial", Font.BOLD, 65));
        welcomeIcon.setForeground(new Color(255, 100, 125));

        welcomePanel.add(welcomeText, BorderLayout.WEST);
        welcomePanel.add(welcomeIcon, BorderLayout.EAST);

        // ================= STATISTICS =================

        JLabel statsHeading = createHeading("Platform Overview");

        JLabel statsSubtitle = createSubtitle(
            "Your college event management statistics."
        );

        JPanel cards = new JPanel(
            new GridLayout(1, 3, 18, 18)
        );

        cards.setOpaque(false);
        cards.setPreferredSize(new Dimension(850, 135));

        cards.add(
            statCard("TOTAL EVENTS", RED, "College events")
        );

        cards.add(
            statCard(
                "TOTAL STUDENTS",
                new Color(235, 45, 75),
                "Registered students"
            )
        );

        cards.add(
            statCard(
                "REGISTRATIONS",
                new Color(255, 90, 110),
                "Total event registrations"
            )
        );

        // ================= QUICK ACTIONS =================

        JLabel actionHeading = createHeading("Quick Actions");

        JLabel actionSubtitle = createSubtitle(
            "Manage your college event operations."
        );

        JPanel actions = new JPanel(
            new GridLayout(2, 3, 18, 18)
        );

        actions.setOpaque(false);
        actions.setPreferredSize(new Dimension(850, 230));

        actions.add(actionButton("ADD NEW EVENT", "Create a new event"));
        actions.add(actionButton("VIEW ALL EVENTS", "Explore events"));
        actions.add(actionButton("UPDATE EVENT", "Edit event details"));
        actions.add(actionButton("DELETE EVENT", "Remove an event"));
        actions.add(actionButton("VIEW STUDENTS", "Student information"));
        actions.add(actionButton("VIEW REGISTRATIONS", "Registration details"));

        // ================= STATISTICS ACTION =================

        JButton fullStatistics = styledButton(
            "VIEW DETAILED STATISTICS   →",
            RED
        );

        fullStatistics.addActionListener(
            e -> new StatisticsFrame()
        );

        JPanel bottomPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 0, 0)
        );

        bottomPanel.setOpaque(false);
        bottomPanel.add(fullStatistics);

        // ================= CONTENT PANEL =================

        JPanel content = new JPanel();

        content.setLayout(
            new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        content.setBackground(BG);

        content.add(welcomePanel);
        content.add(Box.createVerticalStrut(25));

        content.add(statsHeading);
        content.add(Box.createVerticalStrut(5));
        content.add(statsSubtitle);
        content.add(Box.createVerticalStrut(16));
        content.add(cards);

        content.add(Box.createVerticalStrut(27));

        content.add(actionHeading);
        content.add(Box.createVerticalStrut(5));
        content.add(actionSubtitle);
        content.add(Box.createVerticalStrut(16));
        content.add(actions);

        content.add(Box.createVerticalStrut(20));
        content.add(bottomPanel);

        content.add(Box.createVerticalStrut(25));

        JLabel footer = new JLabel(
            "EVENTIFY | COLLEGE EVENT MANAGEMENT SYSTEM"
        );

        footer.setFont(new Font("Arial", Font.PLAIN, 10));
        footer.setForeground(MUTED);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(footer);

        JPanel centered = new JPanel(new GridBagLayout());
        centered.setBackground(BG);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;

        centered.add(content, gbc);

        JScrollPane scrollPane = new JScrollPane(centered);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(BG);
        scrollPane.getVerticalScrollBar().setUnitIncrement(18);

        main.add(header, BorderLayout.NORTH);
        main.add(scrollPane, BorderLayout.CENTER);

        add(sidebar, BorderLayout.WEST);
        add(main, BorderLayout.CENTER);

        // ================= NAVIGATION ACTIONS =================

        dashboardBtn.addActionListener(e -> loadStatistics());
        addBtn.addActionListener(e -> addEventForm());
        eventsBtn.addActionListener(e -> new EventTableFrame());
        updateBtn.addActionListener(e -> new UpdateEventFrame());
        deleteBtn.addActionListener(e -> new DeleteEventFrame());
        studentsBtn.addActionListener(e -> new StudentTableFrame());

        registrationsBtn.addActionListener(
            e -> new RegistrationTableFrame()
        );

        statisticsBtn.addActionListener(
            e -> new StatisticsFrame()
        );

        logoutBtn.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout Confirmation",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                new LoginFrame();
                dispose();
            }
        });

        loadStatistics();

        setVisible(true);
    }

    // ================= STYLED BUTTON =================

    private JButton styledButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setForeground(WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BRIGHT_RED, 1),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)
            )
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.addMouseListener(
            new java.awt.event.MouseAdapter() {

                public void mouseEntered(java.awt.event.MouseEvent e) {
                    button.setBackground(BRIGHT_RED);
                }

                public void mouseExited(java.awt.event.MouseEvent e) {
                    button.setBackground(color);
                }
            }
        );

        return button;
    }

    // ================= SIDEBAR HEADING =================

    private void addSidebarHeading(JPanel panel, String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Arial", Font.BOLD, 10));
        label.setForeground(MUTED);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(label);
        panel.add(Box.createVerticalStrut(12));
    }

    // ================= SIDEBAR BUTTON =================

    private JButton menuButton(String name) {

        JButton button = new JButton(name);

        button.setForeground(WHITE);
        button.setBackground(SIDEBAR);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);

        button.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                    0, 3, 0, 0, SIDEBAR
                ),
                BorderFactory.createEmptyBorder(
                    13, 12, 13, 8
                )
            )
        );

        button.setMaximumSize(
            new Dimension(215, 45)
        );

        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.addMouseListener(
            new java.awt.event.MouseAdapter() {

                public void mouseEntered(java.awt.event.MouseEvent e) {

                    button.setBackground(new Color(65, 12, 29));

                    button.setBorder(
                        BorderFactory.createCompoundBorder(
                            BorderFactory.createMatteBorder(
                                0, 3, 0, 0, BRIGHT_RED
                            ),
                            BorderFactory.createEmptyBorder(
                                13, 12, 13, 8
                            )
                        )
                    );
                }

                public void mouseExited(java.awt.event.MouseEvent e) {

                    button.setBackground(SIDEBAR);

                    button.setBorder(
                        BorderFactory.createCompoundBorder(
                            BorderFactory.createMatteBorder(
                                0, 3, 0, 0, SIDEBAR
                            ),
                            BorderFactory.createEmptyBorder(
                                13, 12, 13, 8
                            )
                        )
                    );
                }
            }
        );

        return button;
    }

    // ================= HEADING =================

    private JLabel createHeading(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 21));
        label.setForeground(WHITE);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private JLabel createSubtitle(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(MUTED);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    // ================= STATISTICS CARD =================

    private JPanel statCard(
        String title,
        Color accent,
        String description
    ) {

        JPanel card = new JPanel();

        card.setLayout(
            new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBackground(PANEL);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                    1, 3, 1, 1, accent
                ),
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER),
                    BorderFactory.createEmptyBorder(
                        18, 20, 18, 15
                    )
                )
            )
        );

        JLabel name = new JLabel(title);
        name.setFont(new Font("Arial", Font.BOLD, 11));
        name.setForeground(MUTED);

        JLabel value = new JLabel("0");
        value.setFont(new Font("Arial", Font.BOLD, 31));
        value.setForeground(accent);

        JLabel info = new JLabel(description);
        info.setFont(new Font("Arial", Font.PLAIN, 11));
        info.setForeground(MUTED);

        if (title.equals("TOTAL EVENTS")) {
            eventValue = value;
        } else if (title.equals("TOTAL STUDENTS")) {
            studentValue = value;
        } else {
            registrationValue = value;
        }

        card.add(name);
        card.add(Box.createVerticalStrut(9));
        card.add(value);
        card.add(Box.createVerticalStrut(5));
        card.add(info);

        return card;
    }

    // ================= LOAD STATISTICS =================

    private void loadStatistics() {

        eventValue.setText(
            String.valueOf(stats.getTotalEvents())
        );

        studentValue.setText(
            String.valueOf(stats.getTotalStudents())
        );

        registrationValue.setText(
            String.valueOf(stats.getTotalRegistrations())
        );
    }

    // ================= QUICK ACTION BUTTON =================

    private JButton actionButton(
        String title,
        String description
    ) {

        JButton button = new JButton();

        button.setLayout(
            new BoxLayout(button, BoxLayout.Y_AXIS)
        );

        button.setBackground(PANEL);
        button.setFocusPainted(false);

        button.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(
                    17, 18, 17, 18
                )
            )
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        titleLabel.setForeground(BRIGHT_RED);

        JLabel descriptionLabel = new JLabel(description);

        descriptionLabel.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        descriptionLabel.setForeground(MUTED);

        JLabel arrow = new JLabel("OPEN  →");

        arrow.setFont(
            new Font("Arial", Font.BOLD, 10)
        );

        arrow.setForeground(WHITE);

        button.add(titleLabel);
        button.add(Box.createVerticalStrut(8));
        button.add(descriptionLabel);
        button.add(Box.createVerticalGlue());
        button.add(arrow);

        button.addActionListener(e -> {

            switch (title) {

                case "ADD NEW EVENT":
                    addEventForm();
                    break;

                case "VIEW ALL EVENTS":
                    new EventTableFrame();
                    break;

                case "UPDATE EVENT":
                    new UpdateEventFrame();
                    break;

                case "DELETE EVENT":
                    new DeleteEventFrame();
                    break;

                case "VIEW STUDENTS":
                    new StudentTableFrame();
                    break;

                case "VIEW REGISTRATIONS":
                    new RegistrationTableFrame();
                    break;
            }
        });

        button.addMouseListener(
            new java.awt.event.MouseAdapter() {

                public void mouseEntered(java.awt.event.MouseEvent e) {

                    button.setBackground(new Color(48, 15, 30));

                    button.setBorder(
                        BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                BRIGHT_RED, 2
                            ),
                            BorderFactory.createEmptyBorder(
                                16, 17, 16, 17
                            )
                        )
                    );
                }

                public void mouseExited(java.awt.event.MouseEvent e) {

                    button.setBackground(PANEL);

                    button.setBorder(
                        BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                BORDER, 1
                            ),
                            BorderFactory.createEmptyBorder(
                                17, 18, 17, 18
                            )
                        )
                    );
                }
            }
        );

        return button;
    }

    // ================= ADD EVENT FORM =================

    private void addEventForm() {
        new AddEventFrame(() -> loadStatistics());
    }
}
