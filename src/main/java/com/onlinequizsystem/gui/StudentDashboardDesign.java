package com.onlinequizsystem.gui;

public class StudentDashboardDesign extends javax.swing.JFrame {

    public StudentDashboardDesign() {
        this(null);
    }

    /** The dashboard of the student who logged in. StudentLogin gives it the account. */
    public StudentDashboardDesign(Student student) {
        this.student = student;
        initComponents();
        setSize(1100, 700);
        setLocationRelativeTo(null);
        showStudent();
        showQuizCards();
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
        sidebarPanel = new javax.swing.JPanel();
        menuLabel = new javax.swing.JLabel();
        takeQuizButton = new javax.swing.JButton();
        quizResultButton = new javax.swing.JButton();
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

        headerPanel.setBackground(new java.awt.Color(153, 0, 153));
        headerPanel.setLayout(null);

        logoLabel.setFont(new java.awt.Font("Dialog", 1, 20)); // NOI18N
        logoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logoLabel.setOpaque(true);
        logoLabel.setText("Q");
        headerPanel.add(logoLabel);
        logoLabel.setBounds(22, 15, 40, 40);

        titleLabel.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        titleLabel.setText("Online Quiz System");
        headerPanel.add(titleLabel);
        titleLabel.setBounds(74, 12, 320, 26);

        subtitleLabel.setFont(new java.awt.Font("Dialog", 0, 12)); // NOI18N
        subtitleLabel.setText("Student Dashboard");
        headerPanel.add(subtitleLabel);
        subtitleLabel.setBounds(74, 40, 320, 18);

        getContentPane().add(headerPanel);
        headerPanel.setBounds(0, 0, 1100, 70);

        sidebarPanel.setBackground(new java.awt.Color(94, 16, 88));
        sidebarPanel.setLayout(null);

        menuLabel.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        menuLabel.setText("MENU");
        sidebarPanel.add(menuLabel);
        menuLabel.setBounds(24, 26, 120, 18);

        takeQuizButton.setBorderPainted(false);
        takeQuizButton.setFocusPainted(false);
        takeQuizButton.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        takeQuizButton.setText("Take Quiz");
        sidebarPanel.add(takeQuizButton);
        takeQuizButton.setBounds(14, 52, 192, 46);

        quizResultButton.setBorderPainted(false);
        quizResultButton.setFocusPainted(false);
        quizResultButton.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        quizResultButton.setText("Quiz Result");
        sidebarPanel.add(quizResultButton);
        quizResultButton.setBounds(14, 106, 192, 46);

        footerLabel2.setFont(new java.awt.Font("Dialog", 0, 12)); // NOI18N
        footerLabel2.setText("Singleton + Factory");
        sidebarPanel.add(footerLabel2);
        footerLabel2.setBounds(24, 588, 180, 18);

        getContentPane().add(sidebarPanel);
        sidebarPanel.setBounds(0, 70, 220, 630);

        contentPanel.setLayout(null);

        welcomeLabel.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        welcomeLabel.setText("Welcome back");
        contentPanel.add(welcomeLabel);
        welcomeLabel.setBounds(30, 28, 520, 34);

        hintLabel.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        hintLabel.setText("Choose a quiz and start your attempt.");
        contentPanel.add(hintLabel);
        hintLabel.setBounds(30, 64, 520, 20);

        card1Panel.setLayout(null);

        card1Title.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        card1Title.setText("Quiz Title");
        card1Panel.add(card1Title);
        card1Title.setBounds(18, 16, 214, 22);

        card1Meta.setFont(new java.awt.Font("Dialog", 0, 12)); // NOI18N
        card1Meta.setText("0 questions");
        card1Panel.add(card1Meta);
        card1Meta.setBounds(18, 44, 214, 18);

        card1Start.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        card1Start.setText("Start");
        card1Start.setBorderPainted(false);
        card1Start.setFocusPainted(false);
        card1Panel.add(card1Start);
        card1Start.setBounds(18, 96, 100, 34);

        contentPanel.add(card1Panel);
        card1Panel.setBounds(30, 104, 250, 150);

        card2Panel.setLayout(null);

        card2Title.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        card2Title.setText("Quiz Title");
        card2Panel.add(card2Title);
        card2Title.setBounds(18, 16, 214, 22);

        card2Meta.setFont(new java.awt.Font("Dialog", 0, 12)); // NOI18N
        card2Meta.setText("0 questions");
        card2Panel.add(card2Meta);
        card2Meta.setBounds(18, 44, 214, 18);

        card2Start.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        card2Start.setText("Start");
        card2Start.setBorderPainted(false);
        card2Start.setFocusPainted(false);
        card2Panel.add(card2Start);
        card2Start.setBounds(18, 96, 100, 34);

        contentPanel.add(card2Panel);
        card2Panel.setBounds(315, 104, 250, 150);

        card3Panel.setLayout(null);

        card3Title.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        card3Title.setText("Quiz Title");
        card3Panel.add(card3Title);
        card3Title.setBounds(18, 16, 214, 22);

        card3Meta.setFont(new java.awt.Font("Dialog", 0, 12)); // NOI18N
        card3Meta.setText("0 questions");
        card3Panel.add(card3Meta);
        card3Meta.setBounds(18, 44, 214, 18);

        card3Start.setBorderPainted(false);
        card3Start.setFocusPainted(false);
        card3Start.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        card3Start.setText("Start");
        card3Panel.add(card3Start);
        card3Start.setBounds(18, 96, 100, 34);

        contentPanel.add(card3Panel);
        card3Panel.setBounds(600, 104, 250, 150);

        getContentPane().add(contentPanel);
        contentPanel.setBounds(220, 70, 880, 630);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new StudentDashboardDesign().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel card1Meta;
    private javax.swing.JPanel card1Panel;
    private javax.swing.JButton card1Start;
    private javax.swing.JLabel card1Title;
    private javax.swing.JLabel card2Meta;
    private javax.swing.JPanel card2Panel;
    private javax.swing.JButton card2Start;
    private javax.swing.JLabel card2Title;
    private javax.swing.JLabel card3Meta;
    private javax.swing.JPanel card3Panel;
    private javax.swing.JButton card3Start;
    private javax.swing.JLabel card3Title;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel footerLabel2;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel hintLabel;
    private javax.swing.JLabel logoLabel;
    private javax.swing.JLabel menuLabel;
    private javax.swing.JButton quizResultButton;
    private javax.swing.JPanel sidebarPanel;
    private javax.swing.JLabel subtitleLabel;
    private javax.swing.JButton takeQuizButton;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel welcomeLabel;
    // End of variables declaration//GEN-END:variables

    // ---------------------------------------------------------------
    // Hand written code. It is outside the generated blocks, so opening
    // the Design tab again and saving does not touch it.
    // ---------------------------------------------------------------

    /** Puts the colours of the other pages of the project on the design, so the
     *  running page looks like them. NetBeans rewrites initComponents when the
     *  Design tab is saved, so the colours live here where it cannot touch them. */
    private void applyColors() {
        headerPanel.setBackground(PURPLE);

        logoLabel.setOpaque(true);
        logoLabel.setBackground(java.awt.Color.WHITE);
        logoLabel.setForeground(PURPLE);

        titleLabel.setForeground(java.awt.Color.WHITE);
        subtitleLabel.setForeground(PURPLE_SOFT);


        sidebarPanel.setBackground(SIDEBAR);
        menuLabel.setForeground(PURPLE_SOFT);

        contentPanel.setBackground(new java.awt.Color(244, 246, 251));
        welcomeLabel.setForeground(new java.awt.Color(27, 35, 51));
        hintLabel.setForeground(new java.awt.Color(107, 116, 136));

        styleNavButton(takeQuizButton, true);
        styleNavButton(quizResultButton, false);

        styleCard(card1Panel, card1Title, card1Meta, card1Start);
        styleCard(card2Panel, card2Title, card2Meta, card2Start);
        styleCard(card3Panel, card3Title, card3Meta, card3Start);

        applyFonts(getContentPane());
    }

    /** Uses the same font as the other pages of the project. */
    private void applyFonts(java.awt.Component component) {
        java.awt.Font font = component.getFont();
        if (font != null) {
            component.setFont(new java.awt.Font(FONT_NAME, font.getStyle(), font.getSize()));
        }
        if (component instanceof java.awt.Container) {
            for (java.awt.Component child : ((java.awt.Container) component).getComponents()) {
                applyFonts(child);
            }
        }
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

    /** The student who logged in. StudentLogin reads it from the Users table. */
    private Student student;

    /** Writes the name, the id and the initials of the logged in student in the top bar. */
    private void showStudent() {

        if (student == null) {
            welcomeLabel.setText("Welcome");
            return;
        }

        welcomeLabel.setText("Welcome back, " + student.getFirstName());
    }

    /** Fills the three cards of the design with the quizzes of the student. */
    private void showQuizCards() {
        java.util.List<Quiz> quizzes = QuizManager.getInstance().getQuizzesFor(student);

        showQuizCard(card1Panel, card1Title, card1Meta, card1Start, quizzes, 0);
        showQuizCard(card2Panel, card2Title, card2Meta, card2Start, quizzes, 1);
        showQuizCard(card3Panel, card3Title, card3Meta, card3Start, quizzes, 2);

        if (quizzes.isEmpty()) {
            hintLabel.setText("No quiz yet. Quizzes appear here when your teacher adds one.");
        }
    }

    private void showQuizCard(javax.swing.JPanel panel, javax.swing.JLabel title,
                              javax.swing.JLabel meta, javax.swing.JButton start,
                              java.util.List<Quiz> quizzes, int index) {
        if (index >= quizzes.size()) {
            panel.setVisible(false);
            return;
        }

        final Quiz quiz = quizzes.get(index);
        panel.setVisible(true);
        title.setText(quiz.getTitle());
        meta.setText(quiz.getQuestionCount() + (quiz.getQuestionCount() == 1 ? " question" : " questions"));
        start.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                openQuiz(quiz.getId());
            }
        });
    }

    /** Opens the Take Quiz page on that quiz. */
    private void openQuiz(String quizId) {
        showTakeQuiz();
        takeQuizPage.startQuiz(quizId);
    }

    private TakeQuizPage takeQuizPage;
    private QuizResultPage quizResultPage;

    private static final java.awt.Color NAV_ACTIVE = new java.awt.Color(153, 0, 153);
    private static final java.awt.Color NAV_IDLE = new java.awt.Color(122, 26, 114);
    private static final java.awt.Color SIDEBAR = new java.awt.Color(94, 16, 88);
    private static final java.awt.Color PURPLE = new java.awt.Color(153, 0, 153);
    private static final java.awt.Color PURPLE_SOFT = new java.awt.Color(244, 230, 244);
    private static final String FONT_NAME = "Segoe UI";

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
