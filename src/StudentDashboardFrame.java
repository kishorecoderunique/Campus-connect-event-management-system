
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;

public class StudentDashboardFrame extends JFrame {

    private int studentId;

    // BLACK AND RED THEME
    private final Color BG = new Color(9, 9, 12);
    private final Color PANEL = new Color(27, 27, 32);
    private final Color RED = new Color(181, 18, 38);
    private final Color BRIGHT_RED = new Color(235, 35, 55);
    private final Color DARK_RED = new Color(85, 10, 22);
    private final Color WHITE = new Color(250, 250, 250);
    private final Color MUTED = new Color(170, 170, 180);
    private final Color GREEN = new Color(100, 220, 140);

    private JLabel totalEventsValue;
    private JLabel registrationsValue;
    private JLabel availableEventsValue;

    private JPanel upcomingList;

    public StudentDashboardFrame(int studentId, String email) {

        this.studentId = studentId;

        setTitle("EVENTIFY | Student Portal");
        setSize(1150, 780);
        setMinimumSize(new Dimension(950, 680));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // MAIN PANEL
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(BG);

        // ================= NAVIGATION BAR =================

        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(new Color(15, 15, 19));

        navbar.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(
                    0, 0, 1, 0, DARK_RED
                ),
                BorderFactory.createEmptyBorder(
                    17, 30, 17, 30
                )
            )
        );

        JPanel brandPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 0, 0)
        );
        brandPanel.setOpaque(false);

        JLabel brand = new JLabel("EVENTIFY");
        brand.setFont(new Font("Arial", Font.BOLD, 27));
        brand.setForeground(WHITE);

        JLabel brandTag = new JLabel("  / STUDENT PORTAL");
        brandTag.setFont(new Font("Arial", Font.BOLD, 11));
        brandTag.setForeground(BRIGHT_RED);

        brandPanel.add(brand);
        brandPanel.add(brandTag);

        JPanel navButtons = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 9, 0)
        );
        navButtons.setOpaque(false);

        JButton dashboardBtn = createNavButton("Dashboard");
        JButton eventsBtn = createNavButton("Events");
        JButton registrationsBtn = createNavButton("Registrations");
        JButton profileBtn = createNavButton("Profile");
        JButton logoutBtn = createNavButton("Logout");

        navButtons.add(dashboardBtn);
        navButtons.add(eventsBtn);
        navButtons.add(registrationsBtn);
        navButtons.add(profileBtn);
        navButtons.add(logoutBtn);

        navbar.add(brandPanel, BorderLayout.WEST);
        navbar.add(navButtons, BorderLayout.EAST);

        // ================= DASHBOARD CONTENT =================

        JPanel content = new JPanel();
        content.setLayout(
            new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        content.setBackground(BG);

        content.setBorder(
            BorderFactory.createEmptyBorder(
                30, 30, 30, 30
            )
        );

        content.setPreferredSize(new Dimension(1000, 1000));
        content.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ================= WELCOME BANNER =================

        GradientPanel hero = new GradientPanel(
            new Color(105, 10, 28),
            new Color(190, 20, 42)
        );

        hero.setLayout(new BorderLayout());

        hero.setBorder(
            BorderFactory.createEmptyBorder(
                30, 35, 30, 35
            )
        );

        hero.setPreferredSize(new Dimension(940, 170));
        hero.setMinimumSize(new Dimension(500, 170));
        hero.setMaximumSize(new Dimension(940, 170));
        hero.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel heroText = new JPanel();
        heroText.setOpaque(false);

        heroText.setLayout(
            new BoxLayout(heroText, BoxLayout.Y_AXIS)
        );

        JLabel welcome = new JLabel(
            "Welcome Back, " + getStudentName() + "!"
        );

        welcome.setFont(
            new Font("Arial", Font.BOLD, 30)
        );

        welcome.setForeground(Color.WHITE);

        JLabel heroSubtitle = new JLabel(
            "Your campus journey starts here. Explore, participate and achieve."
        );

        heroSubtitle.setFont(
            new Font("Arial", Font.PLAIN, 14)
        );

        heroSubtitle.setForeground(
            new Color(255, 220, 225)
        );

        JLabel studentIdLabel = new JLabel(
            "STUDENT ID : " + studentId
        );

        studentIdLabel.setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        studentIdLabel.setForeground(Color.WHITE);

        heroText.add(welcome);
        heroText.add(Box.createVerticalStrut(12));
        heroText.add(heroSubtitle);
        heroText.add(Box.createVerticalStrut(20));
        heroText.add(studentIdLabel);

        JLabel heroIcon = new JLabel("✦");
        heroIcon.setFont(
            new Font("Arial", Font.BOLD, 85)
        );
        heroIcon.setForeground(
            new Color(255, 220, 225)
        );

        hero.add(heroText, BorderLayout.WEST);
        hero.add(heroIcon, BorderLayout.EAST);

        // ================= STATISTICS =================

        JLabel statsTitle = createHeading("Your Overview");

        JLabel statsSubtitle = createSubtitle(
            "Your event activity at a glance."
        );

        JPanel statsPanel = new JPanel(
            new GridLayout(1, 3, 18, 18)
        );

        statsPanel.setOpaque(false);
        statsPanel.setPreferredSize(
            new Dimension(940, 125)
        );
        statsPanel.setMaximumSize(
            new Dimension(940, 125)
        );
        statsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        statsPanel.add(createStatCard(
            "TOTAL EVENTS",
            "0",
            "All college events",
            BRIGHT_RED
        ));

        statsPanel.add(createStatCard(
            "MY REGISTRATIONS",
            "0",
            "Events you joined",
            new Color(255, 95, 105)
        ));

        statsPanel.add(createStatCard(
            "AVAILABLE EVENTS",
            "0",
            "Open for registration",
            new Color(255, 145, 145)
        ));

        // ================= FEATURE CARDS =================

        JLabel actionTitle = createHeading(
            "Explore Your Dashboard"
        );

        JLabel actionSubtitle = createSubtitle(
            "Choose what you want to do today."
        );

        JPanel actionPanel = new JPanel(
            new GridLayout(2, 2, 20, 20)
        );

        actionPanel.setOpaque(false);
        actionPanel.setPreferredSize(
            new Dimension(940, 270)
        );
        actionPanel.setMaximumSize(
            new Dimension(940, 270)
        );
        actionPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel viewCard = createFeatureCard(
            "01",
            "Explore Events",
            "Discover upcoming college events and activities.",
            "EXPLORE NOW  →",
            BRIGHT_RED
        );

        JPanel registerCard = createFeatureCard(
            "02",
            "Register for Events",
            "Choose your favourite events and reserve your seat.",
            "REGISTER NOW  →",
            new Color(255, 90, 105)
        );

        JPanel myRegistrationsCard = createFeatureCard(
            "03",
            "My Registrations",
            "View all events you have registered for.",
            "VIEW REGISTRATIONS  →",
            new Color(255, 125, 125)
        );

        JPanel profileCard = createFeatureCard(
            "04",
            "My Profile",
            "View your student information and account details.",
            "VIEW PROFILE  →",
            new Color(225, 65, 85)
        );

        actionPanel.add(viewCard);
        actionPanel.add(registerCard);
        actionPanel.add(myRegistrationsCard);
        actionPanel.add(profileCard);

        // ================= UPCOMING EVENTS =================

        JLabel upcomingTitle = createHeading(
            "Upcoming Events"
        );

        JLabel upcomingSubtitle = createSubtitle(
            "Complete campus schedule - nearest event first."
        );

        upcomingList = new JPanel();

        upcomingList.setLayout(
            new BoxLayout(upcomingList, BoxLayout.Y_AXIS)
        );

        upcomingList.setBackground(BG);
        upcomingList.setAlignmentX(Component.CENTER_ALIGNMENT);

        upcomingList.setPreferredSize(
            new Dimension(940, 300)
        );

        upcomingList.setMaximumSize(
            new Dimension(940, Integer.MAX_VALUE)
        );

        loadUpcomingEvents();

        // ================= FOOTER =================

        JLabel footer = new JLabel(
            "EVENTIFY | COLLEGE EVENT MANAGEMENT SYSTEM | STUDENT PORTAL"
        );

        footer.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );

        footer.setForeground(MUTED);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        // ================= ADD CONTENT =================

        content.add(hero);
        content.add(Box.createVerticalStrut(30));

        content.add(statsTitle);
        content.add(Box.createVerticalStrut(6));
        content.add(statsSubtitle);
        content.add(Box.createVerticalStrut(18));
        content.add(statsPanel);

        content.add(Box.createVerticalStrut(30));

        content.add(actionTitle);
        content.add(Box.createVerticalStrut(6));
        content.add(actionSubtitle);
        content.add(Box.createVerticalStrut(18));
        content.add(actionPanel);

        content.add(Box.createVerticalStrut(30));

        content.add(upcomingTitle);
        content.add(Box.createVerticalStrut(6));
        content.add(upcomingSubtitle);
        content.add(Box.createVerticalStrut(18));
        content.add(upcomingList);

        content.add(Box.createVerticalStrut(25));
        content.add(footer);

        // ================= SCROLL PANEL =================

        JPanel centeredPanel = new JPanel(
            new GridBagLayout()
        );

        centeredPanel.setBackground(BG);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.weighty = 0.0;

        centeredPanel.add(content, gbc);

        JScrollPane scrollPane = new JScrollPane(
            centeredPanel
        );

        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(BG);

        scrollPane.getVerticalScrollBar().setUnitIncrement(18);

        // ================= BUTTON ACTIONS =================

        dashboardBtn.addActionListener(e -> {
            scrollPane.getVerticalScrollBar().setValue(0);
            refreshDashboard();
        });

        eventsBtn.addActionListener(e -> {
            new EventTableFrame();
        });

        registrationsBtn.addActionListener(e -> {
            viewMyRegistrations();
        });

        profileBtn.addActionListener(e -> {
            new StudentProfileFrame(studentId);
        });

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

        // FEATURE CARD ACTIONS

        viewCard.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new EventTableFrame();
            }
        });

        registerCard.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                registerForEvent();
            }
        });

        myRegistrationsCard.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                viewMyRegistrations();
            }
        });

        profileCard.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new StudentProfileFrame(studentId);
            }
        });

        main.add(navbar, BorderLayout.NORTH);
        main.add(scrollPane, BorderLayout.CENTER);

        add(main);

        loadStatistics();

        setVisible(true);
    }

    // ================= HEADING =================
private JLabel createHeading(String text) {

    JLabel label = new JLabel(text);

    label.setFont(
        new Font("Arial", Font.BOLD, 21)
    );

    label.setForeground(WHITE);

    label.setHorizontalAlignment(SwingConstants.CENTER);
    label.setAlignmentX(Component.CENTER_ALIGNMENT);

    return label;
}

    private JLabel createSubtitle(String text) {

    JLabel label = new JLabel(text);

    label.setFont(
        new Font("Arial", Font.PLAIN, 13)
    );

    label.setForeground(MUTED);

    label.setHorizontalAlignment(SwingConstants.CENTER);
    label.setAlignmentX(Component.CENTER_ALIGNMENT);

    return label;
}
    // ================= NAVIGATION BUTTON =================

    private JButton createNavButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(WHITE);
        button.setBackground(new Color(38, 25, 30));
        button.setFocusPainted(false);

        button.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(85, 25, 35)
                ),
                BorderFactory.createEmptyBorder(
                    11, 14, 11, 14
                )
            )
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.addMouseListener(new MouseAdapter() {

            public void mouseEntered(MouseEvent e) {
                button.setBackground(RED);
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(
                    new Color(38, 25, 30)
                );
            }
        });

        return button;
    }

    // ================= STATISTICS CARD =================

    private JPanel createStatCard(
        String title,
        String value,
        String description,
        Color accent
    ) {

        GlassPanel card = new GlassPanel(accent);

        card.setLayout(
            new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBorder(
            BorderFactory.createEmptyBorder(
                15, 20, 15, 20
            )
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 11)
        );
        titleLabel.setForeground(MUTED);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(
            new Font("Arial", Font.BOLD, 30)
        );
        valueLabel.setForeground(accent);

        JLabel descriptionLabel = new JLabel(description);
        descriptionLabel.setFont(
            new Font("Arial", Font.PLAIN, 11)
        );
        descriptionLabel.setForeground(MUTED);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(7));
        card.add(valueLabel);
        card.add(Box.createVerticalStrut(3));
        card.add(descriptionLabel);

        if (title.equals("TOTAL EVENTS")) {
            totalEventsValue = valueLabel;
        } else if (title.equals("MY REGISTRATIONS")) {
            registrationsValue = valueLabel;
        } else {
            availableEventsValue = valueLabel;
        }

        return card;
    }

    // ================= FEATURE CARD =================

    private JPanel createFeatureCard(
        String number,
        String title,
        String description,
        String action,
        Color accent
    ) {

        GlassPanel card = new GlassPanel(accent);

        card.setLayout(
            new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBorder(
            BorderFactory.createEmptyBorder(
                19, 22, 17, 22
            )
        );

        card.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        JLabel numberLabel = new JLabel(number);
        numberLabel.setFont(
            new Font("Arial", Font.BOLD, 13)
        );
        numberLabel.setForeground(accent);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(
            new Font("Arial", Font.BOLD, 18)
        );
        titleLabel.setForeground(WHITE);

        JLabel descriptionLabel = new JLabel(
            "<html><div style='width:320px'>" +
            description + "</div></html>"
        );

        descriptionLabel.setFont(
            new Font("Arial", Font.PLAIN, 12)
        );
        descriptionLabel.setForeground(MUTED);

        JLabel actionLabel = new JLabel(action);
        actionLabel.setFont(
            new Font("Arial", Font.BOLD, 11)
        );
        actionLabel.setForeground(accent);

        card.add(numberLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(descriptionLabel);
        card.add(Box.createVerticalGlue());
        card.add(actionLabel);

        return card;
    }

    // ================= GLASS PANEL =================

    private class GlassPanel extends JPanel {

        private Color accent;
        private float hoverValue = 0;
        private Timer hoverTimer;

        GlassPanel(Color accent) {

            this.accent = accent;
            setOpaque(false);

            addMouseListener(new MouseAdapter() {

                public void mouseEntered(MouseEvent e) {
                    animateHover(true);
                }

                public void mouseExited(MouseEvent e) {
                    animateHover(false);
                }
            });
        }

        private void animateHover(boolean entering) {

            if (hoverTimer != null &&
                hoverTimer.isRunning()) {
                hoverTimer.stop();
            }

            hoverTimer = new Timer(15, null);

            hoverTimer.addActionListener(e -> {

                if (entering) {
                    hoverValue = Math.min(
                        1, hoverValue + 0.10f
                    );
                } else {
                    hoverValue = Math.max(
                        0, hoverValue - 0.10f
                    );
                }

                repaint();

                if (hoverValue == 1 || hoverValue == 0) {
                    hoverTimer.stop();
                }
            });

            hoverTimer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            g2.setColor(new Color(28, 26, 31));

            g2.fill(
                new RoundRectangle2D.Float(
                    2, 2, w - 4, h - 4, 24, 24
                )
            );

            int alpha = 75 + (int)(hoverValue * 170);

            g2.setColor(new Color(
                accent.getRed(),
                accent.getGreen(),
                accent.getBlue(),
                alpha
            ));

            g2.setStroke(
                new BasicStroke(
                    1.2f + hoverValue * 1.8f
                )
            );

            g2.draw(
                new RoundRectangle2D.Float(
                    2, 2, w - 4, h - 4, 24, 24
                )
            );

            if (hoverValue > 0) {

                g2.setColor(new Color(
                    accent.getRed(),
                    accent.getGreen(),
                    accent.getBlue(),
                    (int)(hoverValue * 35)
                ));

                g2.fill(
                    new RoundRectangle2D.Float(
                        2, 2, w - 4, h - 4, 24, 24
                    )
                );
            }

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ================= GRADIENT PANEL =================

    private class GradientPanel extends JPanel {

        private Color color1;
        private Color color2;

        GradientPanel(Color color1, Color color2) {
            this.color1 = color1;
            this.color2 = color2;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            GradientPaint gradient = new GradientPaint(
                0, 0, color1,
                getWidth(), getHeight(), color2
            );

            g2.setPaint(gradient);

            g2.fillRoundRect(
                0, 0, getWidth(), getHeight(), 30, 30
            );

            g2.setColor(
                new Color(255, 255, 255, 25)
            );

            g2.fillOval(
                getWidth() - 160, -75, 220, 220
            );

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ================= GET STUDENT NAME =================

    private String getStudentName() {

        String name = "Student";

        String sql =
            "SELECT name FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    name = rs.getString("name");
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error loading student name: " + e.getMessage()
            );
        }

        return name;
    }

    // ================= LOAD STATISTICS =================

    private void loadStatistics() {

        String eventSql =
            "SELECT COUNT(*) FROM events";

        String registrationSql =
            "SELECT COUNT(*) FROM registrations WHERE student_id = ?";

        String availableSql =
            "SELECT COUNT(*) FROM (" +
            "SELECT e.event_id FROM events e " +
            "LEFT JOIN registrations r ON e.event_id = r.event_id " +
            "WHERE e.event_date >= CURDATE() " +
            "GROUP BY e.event_id, e.max_participants " +
            "HAVING e.max_participants > COUNT(r.registration_id)" +
            ") AS available_events";

        try (Connection con = DBConnection.getConnection()) {

            try (PreparedStatement ps =
                    con.prepareStatement(eventSql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    totalEventsValue.setText(
                        String.valueOf(rs.getInt(1))
                    );
                }
            }

            try (PreparedStatement ps =
                    con.prepareStatement(registrationSql)) {

                ps.setInt(1, studentId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        registrationsValue.setText(
                            String.valueOf(rs.getInt(1))
                        );
                    }
                }
            }

            try (PreparedStatement ps =
                    con.prepareStatement(availableSql);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    availableEventsValue.setText(
                        String.valueOf(rs.getInt(1))
                    );
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Statistics Error: " + e.getMessage()
            );
        }
    }

    // ================= LOAD ALL UPCOMING EVENTS =================

    private void loadUpcomingEvents() {

        upcomingList.removeAll();

        String sql =
            "SELECT e.event_id, e.event_name, e.category, " +
            "e.event_date, e.venue, e.max_participants, " +
            "COUNT(r.registration_id) AS registered, " +
            "(e.max_participants - COUNT(r.registration_id)) AS available " +
            "FROM events e " +
            "LEFT JOIN registrations r ON e.event_id = r.event_id " +
            "WHERE e.event_date >= CURDATE() " +
            "GROUP BY e.event_id, e.event_name, e.category, " +
            "e.event_date, e.venue, e.max_participants " +
            "ORDER BY e.event_date ASC, e.event_id ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            int count = 0;

            while (rs.next()) {

                count++;

                String name = rs.getString("event_name");
                String category = rs.getString("category");
                String date = rs.getString("event_date");
                String venue = rs.getString("venue");

                int totalSeats = rs.getInt("max_participants");
                int registered = rs.getInt("registered");
                int available = rs.getInt("available");

                boolean full = available <= 0;

                // EVENT CARD
                JPanel eventCard = new JPanel(
                    new BorderLayout(15, 5)
                );

                eventCard.setBackground(PANEL);

                eventCard.setBorder(
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                            1, 3, 1, 1,
                            full ? MUTED : BRIGHT_RED
                        ),
                        BorderFactory.createEmptyBorder(
                            14, 18, 14, 18
                        )
                    )
                );

                eventCard.setPreferredSize(
                    new Dimension(940, 90)
                );

                eventCard.setMaximumSize(
                    new Dimension(940, 90)
                );

                eventCard.setAlignmentX(
                    Component.CENTER_ALIGNMENT
                );

                // LEFT EVENT DETAILS
                JPanel details = new JPanel();

                details.setOpaque(false);

                details.setLayout(
                    new BoxLayout(
                        details, BoxLayout.Y_AXIS
                    )
                );

                JLabel eventName = new JLabel(name);

                eventName.setFont(
                    new Font("Arial", Font.BOLD, 16)
                );

                eventName.setForeground(WHITE);

                JLabel eventInfo = new JLabel(
                    category + "  |  " + venue
                );

                eventInfo.setFont(
                    new Font("Arial", Font.PLAIN, 12)
                );

                eventInfo.setForeground(MUTED);

                JLabel seatInfo = new JLabel(
                    "Registered: " + registered +
                    " / " + totalSeats
                );

                seatInfo.setFont(
                    new Font("Arial", Font.PLAIN, 11)
                );

                seatInfo.setForeground(MUTED);

                details.add(eventName);
                details.add(Box.createVerticalStrut(5));
                details.add(eventInfo);
                details.add(Box.createVerticalStrut(4));
                details.add(seatInfo);

                // RIGHT DATE AND SEAT STATUS
                JPanel right = new JPanel();

                right.setOpaque(false);

                right.setLayout(
                    new BoxLayout(
                        right, BoxLayout.Y_AXIS
                    )
                );

                JLabel eventDate = new JLabel(date);

                eventDate.setFont(
                    new Font("Arial", Font.BOLD, 13)
                );

                eventDate.setForeground(BRIGHT_RED);

                eventDate.setAlignmentX(
                    Component.RIGHT_ALIGNMENT
                );

                JLabel seatStatus = new JLabel(
                    full
                    ? "FULLY BOOKED"
                    : available + " SEATS AVAILABLE"
                );

                seatStatus.setFont(
                    new Font("Arial", Font.BOLD, 10)
                );

                seatStatus.setForeground(
                    full ? MUTED : GREEN
                );

                seatStatus.setAlignmentX(
                    Component.RIGHT_ALIGNMENT
                );

                right.add(eventDate);
                right.add(Box.createVerticalStrut(9));
                right.add(seatStatus);

                eventCard.add(details, BorderLayout.WEST);
                eventCard.add(right, BorderLayout.EAST);

                upcomingList.add(eventCard);
                upcomingList.add(
                    Box.createVerticalStrut(12)
                );
            }

            if (count == 0) {

                JLabel empty = new JLabel(
                    "No upcoming events available right now."
                );

                empty.setFont(
                    new Font("Arial", Font.PLAIN, 14)
                );

                empty.setForeground(MUTED);

                empty.setAlignmentX(
                    Component.CENTER_ALIGNMENT
                );

                upcomingList.add(empty);

            } else {

                JLabel countLabel = new JLabel(
                    "Showing all " + count +
                    " upcoming events"
                );

                countLabel.setFont(
                    new Font("Arial", Font.BOLD, 12)
                );

                countLabel.setForeground(BRIGHT_RED);

                countLabel.setAlignmentX(
                    Component.CENTER_ALIGNMENT
                );

                upcomingList.add(
                    Box.createVerticalStrut(8)
                );

                upcomingList.add(countLabel);
            }

        } catch (Exception e) {

            JLabel error = new JLabel(
                "Unable to load upcoming events: " +
                e.getMessage()
            );

            error.setForeground(BRIGHT_RED);
            upcomingList.add(error);

            System.out.println(
                "Upcoming Events Error: " + e.getMessage()
            );
        }

        upcomingList.revalidate();
        upcomingList.repaint();
    }

    // ================= REFRESH DASHBOARD =================

    private void refreshDashboard() {

        loadStatistics();
        loadUpcomingEvents();
    }

    // ================= REGISTER FOR EVENT =================

    
// ================= REGISTER FOR EVENT =================

private void registerForEvent() {

    JComboBox<EventOption> eventBox = new JComboBox<>();

    String sql =
        "SELECT e.event_id, e.event_name, e.event_date, " +
        "e.venue, e.max_participants, " +
        "COUNT(r.registration_id) AS registered, " +
        "(e.max_participants - COUNT(r.registration_id)) AS available " +
        "FROM events e " +
        "LEFT JOIN registrations r ON e.event_id = r.event_id " +
        "WHERE e.event_date >= CURDATE() " +
        "GROUP BY e.event_id, e.event_name, e.event_date, " +
        "e.venue, e.max_participants " +
        "HAVING (e.max_participants - COUNT(r.registration_id)) > 0 " +
        "ORDER BY e.event_date ASC";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            eventBox.addItem(new EventOption(
                rs.getInt("event_id"),
                rs.getString("event_name"),
                rs.getString("event_date"),
                rs.getString("venue"),
                rs.getInt("available")
            ));
        }

    } catch (Exception e) {

        JOptionPane.showMessageDialog(
            this,
            "Error loading events: " + e.getMessage()
        );

        return;
    }

    if (eventBox.getItemCount() == 0) {

        JOptionPane.showMessageDialog(
            this,
            "No upcoming events available for registration!"
        );

        return;
    }

    int result = JOptionPane.showConfirmDialog(
        this,
        eventBox,
        "Select an Event",
        JOptionPane.OK_CANCEL_OPTION
    );

    if (result == JOptionPane.OK_OPTION) {

        EventOption selected =
            (EventOption) eventBox.getSelectedItem();

        if (selected != null) {

            RegistrationService service =
                new RegistrationService();

            service.registerForEvent(studentId, selected.id);

            JOptionPane.showMessageDialog(
                this,
                "Registration request processed!\nCheck My Registrations.",
                "Event Registration",
                JOptionPane.INFORMATION_MESSAGE
            );

            refreshDashboard();
        }
    }
}

    // ================= EVENT OPTION =================

    private static class EventOption {

        int id;
        String name;
        String date;
        String venue;
        int available;

        EventOption(
            int id,
            String name,
            String date,
            String venue,
            int available
        ) {

            this.id = id;
            this.name = name;
            this.date = date;
            this.venue = venue;
            this.available = available;
        }

        @Override
        public String toString() {

            return id + " - " + name +
                   " | Date: " + date +
                   " | Venue: " + venue +
                   " | Available Seats: " + available;
        }
    }

    // ================= MY REGISTRATIONS =================

    private void viewMyRegistrations() {
        new MyRegistrationsFrame(studentId);
    }
}
