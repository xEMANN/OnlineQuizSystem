package com.onlinequizsystem.gui;

public class StudentDashboardDesign extends javax.swing.JFrame {

    public StudentDashboardDesign() {
        initComponents();
        setSize(1100, 700);
        setLocationRelativeTo(null);
        wirePages();
        applyColors();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        logoLabel = new javax.swing.JLabel();
        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        idLabel = new javax.swing.JLabel();
        avatarLabel = new javax.swing.JLabel();
        sidebarPanel = new javax.swing.JPanel();
        menuLabel = new javax.swing.JLabel();
        takeQuizButton = new javax.swing.JButton();
        quizResultButton = new javax.swing.JButton();
        footerLabel = new javax.swing.JLabel();
        footerLabel2 = new javax.swing.JLabel();
        contentPanel = new javax.swing.JPanel();
        welcomeLabel = new javax.swing.JLabel();
        hintLabel = new javax.swing.JLabel();
        card1Panel = new javax.swing.JPanel();
        card1Title = new javax.swing.JLabel();
        card1Meta = new javax.swing.JLabel();
        card1Start = new javax.swing.JButton();
        card2Panel = new javax.swing.JPanel();
        card2Title = new javax.swing.JLabel();
        card2Meta = new javax.swing.JLabel();
        card2Start = new javax.swing.JButton();
        card3Panel = new javax.swing.JPanel();
        card3Title = new javax.swing.JLabel();
        card3Meta = new javax.swing.JLabel();
        card3Start = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Online Quiz System - Student Dashboard");
        getContentPane().setLayout(null);

        headerPanel.setLayout(null);
        headerPanel.setBackground(new java.awt.Color(255, 255, 255));

        logoLabel.setFont(new java.awt.Font("Dialog", 1, 20));
        logoLabel.setForeground(new java.awt.Color(255, 255, 255));
        logoLabel.setText("Q");
        logoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logoLabel.setOpaque(true);
        logoLabel.setBackground(new java.awt.Color(156, 30, 156));

        titleLabel.setFont(new java.awt.Font("Dialog", 1, 18));
        titleLabel.setForeground(new java.awt.Color(27, 35, 51));
        titleLabel.setText("Online Quiz System");

        subtitleLabel.setFont(new java.awt.Font("Dialog", 0, 12));
        subtitleLabel.setForeground(new java.awt.Color(107, 116, 136));
        subtitleLabel.setText("Student Dashboard");

        nameLabel.setFont(new java.awt.Font("Dialog", 1, 14));
        nameLabel.setForeground(new java.awt.Color(27, 35, 51));
        nameLabel.setText("Sara Monir");
        nameLabel.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        idLabel.setFont(new java.awt.Font("Dialog", 0, 12));
        idLabel.setForeground(new java.awt.Color(107, 116, 136));
        idLabel.setText("Student - 2023001");
        idLabel.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);

        avatarLabel.setFont(new java.awt.Font("Dialog", 1, 14));
        avatarLabel.setForeground(new java.awt.Color(156, 30, 156));
        avatarLabel.setText("SM");
        avatarLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        avatarLabel.setOpaque(true);
        avatarLabel.setBackground(new java.awt.Color(244, 230, 244));

        sidebarPanel.setLayout(null);
        sidebarPanel.setBackground(new java.awt.Color(94, 16, 88));

        menuLabel.setFont(new java.awt.Font("Dialog", 1, 12));
        menuLabel.setForeground(new java.awt.Color(138, 147, 166));
        menuLabel.setText("MENU");

        takeQuizButton.setBackground(new java.awt.Color(156, 30, 156));
        takeQuizButton.setFont(new java.awt.Font("Dialog", 1, 14));
        takeQuizButton.setForeground(new java.awt.Color(255, 255, 255));
        takeQuizButton.setText("Take Quiz");
        takeQuizButton.setBorderPainted(false);
        takeQuizButton.setFocusPainted(false);

        quizResultButton.setBackground(new java.awt.Color(122, 26, 114));
        quizResultButton.setFont(new java.awt.Font("Dialog", 1, 14));
        quizResultButton.setForeground(new java.awt.Color(255, 255, 255));
        quizResultButton.setText("Quiz Result");
        quizResultButton.setBorderPainted(false);
        quizResultButton.setFocusPainted(false);

        footerLabel.setFont(new java.awt.Font("Dialog", 0, 12));
        footerLabel.setForeground(new java.awt.Color(138, 147, 166));
        footerLabel.setText("Project #19");

        footerLabel2.setFont(new java.awt.Font("Dialog", 0, 12));
        footerLabel2.setForeground(new java.awt.Color(138, 147, 166));
        footerLabel2.setText("Singleton + Factory");

        contentPanel.setLayout(null);
        contentPanel.setBackground(new java.awt.Color(244, 246, 251));

        welcomeLabel.setFont(new java.awt.Font("Dialog", 1, 24));
        welcomeLabel.setForeground(new java.awt.Color(27, 35, 51));
        welcomeLabel.setText("Welcome back, Sara");

        hintLabel.setFont(new java.awt.Font("Dialog", 0, 14));
        hintLabel.setForeground(new java.awt.Color(107, 116, 136));
        hintLabel.setText("Choose a quiz and start your attempt.");

        card1Panel.setLayout(null);
        card1Panel.setBackground(new java.awt.Color(255, 255, 255));

        card1Title.setFont(new java.awt.Font("Dialog", 1, 14));
        card1Title.setForeground(new java.awt.Color(27, 35, 51));
        card1Title.setText("Quiz Title");

        card1Meta.setFont(new java.awt.Font("Dialog", 0, 12));
        card1Meta.setForeground(new java.awt.Color(107, 116, 136));
        card1Meta.setText("0 questions");

        card1Start.setBackground(new java.awt.Color(156, 30, 156));
        card1Start.setFont(new java.awt.Font("Dialog", 1, 12));
        card1Start.setForeground(new java.awt.Color(255, 255, 255));
        card1Start.setText("Start");
        card1Start.setBorderPainted(false);
        card1Start.setFocusPainted(false);

        card2Panel.setLayout(null);
        card2Panel.setBackground(new java.awt.Color(255, 255, 255));

        card2Title.setFont(new java.awt.Font("Dialog", 1, 14));
        card2Title.setForeground(new java.awt.Color(27, 35, 51));
        card2Title.setText("Quiz Title");

        card2Meta.setFont(new java.awt.Font("Dialog", 0, 12));
        card2Meta.setForeground(new java.awt.Color(107, 116, 136));
        card2Meta.setText("0 questions");

        card2Start.setBackground(new java.awt.Color(156, 30, 156));
        card2Start.setFont(new java.awt.Font("Dialog", 1, 12));
        card2Start.setForeground(new java.awt.Color(255, 255, 255));
        card2Start.setText("Start");
        card2Start.setBorderPainted(false);
        card2Start.setFocusPainted(false);

        card3Panel.setLayout(null);
        card3Panel.setBackground(new java.awt.Color(255, 255, 255));

        card3Title.setFont(new java.awt.Font("Dialog", 1, 14));
        card3Title.setForeground(new java.awt.Color(27, 35, 51));
        card3Title.setText("Quiz Title");

        card3Meta.setFont(new java.awt.Font("Dialog", 0, 12));
        card3Meta.setForeground(new java.awt.Color(107, 116, 136));
        card3Meta.setText("0 questions");

        card3Start.setBackground(new java.awt.Color(156, 30, 156));
        card3Start.setFont(new java.awt.Font("Dialog", 1, 12));
        card3Start.setForeground(new java.awt.Color(255, 255, 255));
        card3Start.setText("Start");
        card3Start.setBorderPainted(false);
        card3Start.setFocusPainted(false);

        getContentPane().add(headerPanel);
        headerPanel.setBounds(0, 0, 1100, 70);

        headerPanel.add(logoLabel);
        logoLabel.setBounds(22, 15, 40, 40);
        headerPanel.add(titleLabel);
        titleLabel.setBounds(74, 12, 320, 26);
        headerPanel.add(subtitleLabel);
        subtitleLabel.setBounds(74, 40, 320, 18);
        headerPanel.add(nameLabel);
        nameLabel.setBounds(820, 14, 180, 22);
        headerPanel.add(idLabel);
        idLabel.setBounds(820, 38, 180, 18);
        headerPanel.add(avatarLabel);
        avatarLabel.setBounds(1022, 15, 44, 44);

        getContentPane().add(sidebarPanel);
        sidebarPanel.setBounds(0, 70, 220, 630);

        sidebarPanel.add(menuLabel);
        menuLabel.setBounds(24, 26, 120, 18);
        sidebarPanel.add(takeQuizButton);
        takeQuizButton.setBounds(14, 52, 192, 46);
        sidebarPanel.add(quizResultButton);
        quizResultButton.setBounds(14, 106, 192, 46);
        sidebarPanel.add(footerLabel);
        footerLabel.setBounds(24, 568, 180, 18);
        sidebarPanel.add(footerLabel2);
        footerLabel2.setBounds(24, 588, 180, 18);

        getContentPane().add(contentPanel);
        contentPanel.setBounds(220, 70, 880, 630);

        contentPanel.add(welcomeLabel);
        welcomeLabel.setBounds(30, 28, 520, 34);
        contentPanel.add(hintLabel);
        hintLabel.setBounds(30, 64, 520, 20);
        contentPanel.add(card1Panel);
        card1Panel.setBounds(30, 104, 250, 150);

        card1Panel.add(card1Title);
        card1Title.setBounds(18, 16, 214, 22);
        card1Panel.add(card1Meta);
        card1Meta.setBounds(18, 44, 214, 18);
        card1Panel.add(card1Start);
        card1Start.setBounds(18, 96, 100, 34);

        contentPanel.add(card2Panel);
        card2Panel.setBounds(315, 104, 250, 150);

        card2Panel.add(card2Title);
        card2Title.setBounds(18, 16, 214, 22);
        card2Panel.add(card2Meta);
        card2Meta.setBounds(18, 44, 214, 18);
        card2Panel.add(card2Start);
        card2Start.setBounds(18, 96, 100, 34);

        contentPanel.add(card3Panel);
        card3Panel.setBounds(600, 104, 250, 150);

        card3Panel.add(card3Title);
        card3Title.setBounds(18, 16, 214, 22);
        card3Panel.add(card3Meta);
        card3Meta.setBounds(18, 44, 214, 18);
        card3Panel.add(card3Start);
        card3Start.setBounds(18, 96, 100, 34);


    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentDashboardDesign().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel logoLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel subtitleLabel;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JLabel idLabel;
    private javax.swing.JLabel avatarLabel;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JLabel menuLabel;
    private javax.swing.JButton takeQuizButton;
    private javax.swing.JButton quizResultButton;
    private javax.swing.JLabel footerLabel;
    private javax.swing.JLabel footerLabel2;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel welcomeLabel;
    private javax.swing.JLabel hintLabel;
    private javax.swing.JPanel card1Panel;
    private javax.swing.JLabel card1Title;
    private javax.swing.JLabel card1Meta;
    private javax.swing.JButton card1Start;
    private javax.swing.JPanel card2Panel;
    private javax.swing.JLabel card2Title;
    private javax.swing.JLabel card2Meta;
    private javax.swing.JButton card2Start;
    private javax.swing.JPanel card3Panel;
    private javax.swing.JLabel card3Title;
    private javax.swing.JLabel card3Meta;
    private javax.swing.JButton card3Start;
    // End of variables declaration//GEN-END:variables

    // ---------------------------------------------------------------
    // Hand written code. It is outside the generated blocks, so opening
    // the Design tab again and saving does not touch it.
    // ---------------------------------------------------------------

    /** Puts the dashboard colours back. NetBeans rewrites initComponents when the
     *  Design tab is saved, so the colours live here where it cannot touch them. */
    private void applyColors() {
        headerPanel.setBackground(new java.awt.Color(255, 255, 255));

        logoLabel.setOpaque(true);
        logoLabel.setBackground(new java.awt.Color(156, 30, 156));
        logoLabel.setForeground(new java.awt.Color(255, 255, 255));

        titleLabel.setForeground(new java.awt.Color(27, 35, 51));
        subtitleLabel.setForeground(new java.awt.Color(107, 116, 136));
        nameLabel.setForeground(new java.awt.Color(27, 35, 51));
        idLabel.setForeground(new java.awt.Color(107, 116, 136));

        avatarLabel.setOpaque(true);
        avatarLabel.setBackground(new java.awt.Color(244, 230, 244));
        avatarLabel.setForeground(new java.awt.Color(156, 30, 156));

        sidebarPanel.setBackground(new java.awt.Color(94, 16, 88));
        menuLabel.setForeground(new java.awt.Color(138, 147, 166));
        footerLabel.setForeground(new java.awt.Color(138, 147, 166));
        footerLabel2.setForeground(new java.awt.Color(138, 147, 166));

        contentPanel.setBackground(new java.awt.Color(244, 246, 251));
        welcomeLabel.setForeground(new java.awt.Color(27, 35, 51));
        hintLabel.setForeground(new java.awt.Color(107, 116, 136));

        styleNavButton(takeQuizButton, true);
        styleNavButton(quizResultButton, false);

        styleCard(card1Panel, card1Title, card1Meta, card1Start);
        styleCard(card2Panel, card2Title, card2Meta, card2Start);
        styleCard(card3Panel, card3Title, card3Meta, card3Start);
    }

    private void styleNavButton(javax.swing.JButton button, boolean active) {
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setForeground(new java.awt.Color(255, 255, 255));
        button.setBackground(active ? NAV_ACTIVE : NAV_IDLE);
    }

    private void styleCard(javax.swing.JPanel panel, javax.swing.JLabel title,
                           javax.swing.JLabel meta, javax.swing.JButton start) {
        panel.setOpaque(true);
        panel.setBackground(new java.awt.Color(255, 255, 255));
        title.setForeground(new java.awt.Color(27, 35, 51));
        meta.setForeground(new java.awt.Color(107, 116, 136));
        start.setOpaque(true);
        start.setBorderPainted(false);
        start.setFocusPainted(false);
        start.setForeground(new java.awt.Color(255, 255, 255));
        start.setBackground(NAV_ACTIVE);
    }

    /** The logged in student. Change the id and the name to match the real login. */
    private final Student student = new Student("2023001", "Sara Monir");

    private TakeQuizPage takeQuizPage;
    private QuizResultPage quizResultPage;

    private static final java.awt.Color NAV_ACTIVE = new java.awt.Color(156, 30, 156);
    private static final java.awt.Color NAV_IDLE = new java.awt.Color(122, 26, 114);

    public Student getStudent() {
        return student;
    }

    private void wirePages() {
        takeQuizPage = new TakeQuizPage(student);
        takeQuizPage.setResultListener(new TakeQuizPage.ResultListener() {
            public void quizFinished(QuizResult result) {
                showResult(result);
            }
        });

        quizResultPage = new QuizResultPage(student);
        quizResultPage.setTakeQuizListener(new QuizResultPage.TakeQuizListener() {
            public void openTakeQuiz() {
                showTakeQuiz();
            }
        });

        takeQuizButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                showTakeQuiz();
            }
        });

        quizResultButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                showQuizResult();
            }
        });

        // keep the open page the same size as the content area when the window is resized
        contentPanel.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                resizeOpenPage();
            }
        });
    }

    private void resizeOpenPage() {
        if (takeQuizPage.getParent() == contentPanel) {
            takeQuizPage.setBounds(0, 0, contentPanel.getWidth(), contentPanel.getHeight());
        }
        if (quizResultPage.getParent() == contentPanel) {
            quizResultPage.setBounds(0, 0, contentPanel.getWidth(), contentPanel.getHeight());
        }
    }

    private void showPage(javax.swing.JComponent page, javax.swing.JButton nav) {
        contentPanel.removeAll();
        page.setBounds(0, 0, contentPanel.getWidth(), contentPanel.getHeight());
        contentPanel.add(page);
        contentPanel.revalidate();
        contentPanel.repaint();
        setActiveNav(nav);
    }

    /** Opens the Take Quiz page inside the content area. */
    public void showTakeQuiz() {
        takeQuizPage.refreshQuizList();
        showPage(takeQuizPage, takeQuizButton);
    }

    /** Opens the Quiz Result page with the newest result of the student. */
    public void showQuizResult() {
        quizResultPage.showLastResult();
        showPage(quizResultPage, quizResultButton);
    }

    /** Opens the Quiz Result page with the result that was just submitted. */
    public void showResult(QuizResult result) {
        quizResultPage.showResult(result);
        showPage(quizResultPage, quizResultButton);
    }

    private void setActiveNav(javax.swing.JButton active) {
        takeQuizButton.setBackground(active == takeQuizButton ? NAV_ACTIVE : NAV_IDLE);
        quizResultButton.setBackground(active == quizResultButton ? NAV_ACTIVE : NAV_IDLE);
    }
}
