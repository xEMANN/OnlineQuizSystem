package com.onlinequizsystem.gui;

import javax.swing.JOptionPane;

public class TakeQuizPage extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TakeQuizPage.class.getName());

    public TakeQuizPage() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        lblTime1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        lblCounter = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jRadioButton1 = new javax.swing.JRadioButton();
        jLabel8 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jRadioButton2 = new javax.swing.JRadioButton();
        jLabel9 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jRadioButton3 = new javax.swing.JRadioButton();
        jLabel10 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jRadioButton4 = new javax.swing.JRadioButton();
        jLabel11 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(153, 0, 153));

        jPanel1.setBackground(new java.awt.Color(247, 243, 250));
        jPanel1.setMinimumSize(new java.awt.Dimension(1100, 700));
        jPanel1.setName(""); // NOI18N

        jPanel2.setBackground(new java.awt.Color(66, 0, 99));

        jLabel1.setFont(new java.awt.Font("Showcard Gothic", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Online Quiz System");

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Welcome, Start Your Quiz Now!");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(410, 410, 410))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(454, 454, 454))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Time :");

        lblTitle.setBackground(new java.awt.Color(255, 255, 255));
        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setText("Quiz Title");

        lblTime1.setText("00:00");

        jLabel5.setFont(new java.awt.Font("Lucida Bright", 0, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 0, 153));
        jLabel5.setText("Please read each question carefully, Good Luck!");

        jPanel3.setBackground(new java.awt.Color(102, 0, 102));

        jPanel4.setBackground(new java.awt.Color(243, 234, 251));
        jPanel4.setToolTipText("");

        jLabel6.setFont(new java.awt.Font("SansSerif", 2, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(102, 0, 102));
        jLabel6.setText("Question Number");

        lblCounter.setBackground(new java.awt.Color(255, 255, 255));
        lblCounter.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblCounter.setText("Question Here");

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(153, 0, 153));
        jButton1.setText("Back");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(153, 0, 153));
        jButton2.setText("Submit");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(153, 0, 153));
        jButton3.setText("Next");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));

        jPanel5.setBackground(new java.awt.Color(102, 0, 102));

        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Option A");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jRadioButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(51, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jRadioButton1)
                    .addComponent(jLabel8))
                .addContainerGap())
        );

        jPanel6.setBackground(new java.awt.Color(102, 0, 102));

        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Option B");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jRadioButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jRadioButton2)
                    .addComponent(jLabel9))
                .addContainerGap())
        );

        jPanel7.setBackground(new java.awt.Color(102, 0, 102));

        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Option C");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jRadioButton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jRadioButton3)
                    .addComponent(jLabel10))
                .addContainerGap())
        );

        jPanel8.setBackground(new java.awt.Color(102, 0, 102));

        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Option D");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jRadioButton4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(9, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jRadioButton4)
                    .addComponent(jLabel11))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(31, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(192, 192, 192)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(107, 107, 107)
                        .addComponent(lblCounter, javax.swing.GroupLayout.PREFERRED_SIZE, 551, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel6)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(348, 348, 348))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblCounter, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(24, 24, 24)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(46, 46, 46))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 797, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addComponent(lblTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(244, 244, 244)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTime1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(142, 142, 142)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(149, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addComponent(lblTime1))
                .addGap(31, 31, 31)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 68, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        nextQuestion();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
         previousQuestion();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int resultId = saveResult();

    if (resultId == -1) {
        JOptionPane.showMessageDialog(
                this,
                "Failed to save quiz result!"
        );
        return;
    }

    QuizResult resultPage = new QuizResult(studentId, resultId);

    resultPage.setLocationRelativeTo(null);
    resultPage.setVisible(true);

    this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new TakeQuizPage().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.JRadioButton jRadioButton4;
    private javax.swing.JLabel lblCounter;
    private javax.swing.JLabel lblTime1;
    private javax.swing.JLabel lblTitle;
    // End of variables declaration//GEN-END:variables

    // ==================== Quiz Data ====================

    private int studentId = -1;
    private int quizId = -1;
    private int currentQuestionIndex = 0;
    private int secondsLeft = 0;

    private boolean submitted = false;

    private final java.util.List<Integer> questionIds =
            new java.util.ArrayList<>();

    private final java.util.List<String> questionTexts =
            new java.util.ArrayList<>();

    private final java.util.Map<Integer, String> questionTypes =
            new java.util.HashMap<>();

    private final java.util.Map<Integer, java.util.List<Integer>> optionIds =
            new java.util.HashMap<>();

    private final java.util.Map<Integer, java.util.List<String>> optionTexts =
            new java.util.HashMap<>();

    // Answers for MCQ and True/False
    private final java.util.Map<Integer, Integer> selectedAnswers =
            new java.util.HashMap<>();

    // Answers for Short Answer
    private final java.util.Map<Integer, String> textAnswers =
            new java.util.HashMap<>();

    // GUI references
    private javax.swing.JRadioButton[] choices;
    private javax.swing.JLabel[] optionLabels;
    private javax.swing.JPanel[] optionPanels;

    private javax.swing.ButtonGroup choicesGroup;
    private javax.swing.JTextArea answerTextArea;
    private javax.swing.JScrollPane answerScrollPane;

    private javax.swing.Timer countdown;

    // ==================== Constructor ====================

    public TakeQuizPage(int studentId, int quizId) {

        initComponents();

        this.studentId = studentId;
        this.quizId = quizId;

        setupUi();
        loadQuiz();
    }

    // ==================== Database Connection ====================

    private java.sql.Connection connection() {
        return com.onlinequizsystem.database.DatabaseConnection
                .getInstance().getConnection();
    }

    // ==================== Setup UI ====================

    private void setupUi() {

        setTitle("Take Quiz");
        setSize(1100, 700);
        setLocationRelativeTo(null);

        setDefaultCloseOperation(
                javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE
        );

        // Existing radio buttons
        choices = new javax.swing.JRadioButton[]{
            jRadioButton1,
            jRadioButton2,
            jRadioButton3,
            jRadioButton4
        };

        // Existing option labels
        optionLabels = new javax.swing.JLabel[]{
            jLabel8,
            jLabel9,
            jLabel10,
            jLabel11
        };

        // Existing option panels
        optionPanels = new javax.swing.JPanel[]{
            jPanel5,
            jPanel6,
            jPanel7,
            jPanel8
        };

        // One selection only
        choicesGroup = new javax.swing.ButtonGroup();

        for (javax.swing.JRadioButton radio : choices) {
            choicesGroup.add(radio);
        }

        // Short Answer text area
        answerTextArea = new javax.swing.JTextArea();

        answerTextArea.setLineWrap(true);
        answerTextArea.setWrapStyleWord(true);
        answerTextArea.setFont(
                new java.awt.Font("Segoe UI", 0, 15)
        );

        answerTextArea.setMargin(
                new java.awt.Insets(10, 10, 10, 10)
        );

        answerScrollPane =
                new javax.swing.JScrollPane(answerTextArea);

        // Window close
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {

                int choice = javax.swing.JOptionPane.showConfirmDialog(
                        TakeQuizPage.this,
                        "Are you sure you want to leave the quiz?",
                        "Exit Quiz",
                        javax.swing.JOptionPane.YES_NO_OPTION
                );

                if (choice == javax.swing.JOptionPane.YES_OPTION) {
                    stopTimer();
                    dispose();
                }
            }
        });

        jButton1.setEnabled(false);
    }

    // ==================== Load Quiz ====================

    private void loadQuiz() {

        if (studentId <= 0 || quizId <= 0) {

            showError("Invalid student or quiz information.");
            dispose();
            return;
        }

        String sql =
                "SELECT Title, Duration "
                + "FROM Quizzes WHERE Quiz_id = ?";

        try (java.sql.PreparedStatement st =
                connection().prepareStatement(sql)) {

            st.setInt(1, quizId);

            try (java.sql.ResultSet rs = st.executeQuery()) {

                if (!rs.next()) {
                    showError("Quiz not found.");
                    dispose();
                    return;
                }

                lblTitle.setText(rs.getString("Title"));

                secondsLeft = rs.getInt("Duration") * 60;

                if (secondsLeft <= 0) {
                    showError("The quiz duration is invalid.");
                    dispose();
                    return;
                }
            }

        } catch (java.sql.SQLException e) {

            e.printStackTrace();
            showError("Could not load quiz information.");
            dispose();
            return;
        }

        loadQuestions();

        if (questionIds.isEmpty()) {
            showError("This quiz has no questions.");
            dispose();
            return;
        }

        loadOptions();

        if (!isDisplayable()) {
            return;
        }

        showQuestion(0);
        startTimer();
    }

    // ==================== Load Questions ====================

    private void loadQuestions() {

        String sql =
                "SELECT Question_id, Question_text, Question_type "
                + "FROM Questions "
                + "WHERE Quiz_id = ? "
                + "ORDER BY Question_id";

        try (java.sql.PreparedStatement st =
                connection().prepareStatement(sql)) {

            st.setInt(1, quizId);

            try (java.sql.ResultSet rs = st.executeQuery()) {

                while (rs.next()) {

                    int id = rs.getInt("Question_id");

                    String text = rs.getString("Question_text");

                    String type = rs.getString("Question_type");

                    if (type == null || type.trim().isEmpty()) {
                        throw new java.sql.SQLException(
                                "Question type is missing for question ID: " + id
                        );
                    }

                    questionIds.add(id);
                    questionTexts.add(text);
                    questionTypes.put(id, type);
                }
            }

        } catch (java.sql.SQLException e) {

            e.printStackTrace();
            showError("Could not load questions: " + e.getMessage());

            questionIds.clear();
            questionTexts.clear();
        }
    }

    // ==================== Load Options ====================

    private void loadOptions() {

        String sql =
                "SELECT Option_id, Option_text "
                + "FROM Options "
                + "WHERE Question_id = ? "
                + "ORDER BY Option_id";

        try (java.sql.PreparedStatement st =
                connection().prepareStatement(sql)) {

            for (Integer questionId : questionIds) {

                java.util.List<Integer> ids =
                        new java.util.ArrayList<>();

                java.util.List<String> texts =
                        new java.util.ArrayList<>();

                st.setInt(1, questionId);

                try (java.sql.ResultSet rs = st.executeQuery()) {

                    while (rs.next()) {

                        ids.add(rs.getInt("Option_id"));
                        texts.add(rs.getString("Option_text"));
                    }
                }

                String type = getQuestionType(questionId);

                if (!type.equals("short")) {

                    if (ids.isEmpty()) {
                        throw new java.sql.SQLException(
                                "No options found for question ID: "
                                + questionId
                        );
                    }

                    if (ids.size() > 4) {
                        throw new java.sql.SQLException(
                                "More than four options found for question ID: "
                                + questionId
                        );
                    }

                    if (type.equals("truefalse") && ids.size() != 2) {
                        throw new java.sql.SQLException(
                                "True/False question must have exactly two options. "
                                + "Question ID: " + questionId
                        );
                    }
                }

                optionIds.put(questionId, ids);
                optionTexts.put(questionId, texts);
            }

        } catch (java.sql.SQLException e) {

            e.printStackTrace();

            showError(
                    "Could not load question options.\n" + e.getMessage()
            );

            questionIds.clear();
        }
    }

    // ==================== Question Type ====================

    private String getQuestionType(int questionId) {

        String type = questionTypes.get(questionId);

        if (type == null) {
            return "unknown";
        }

        type = type.trim().toLowerCase(
                java.util.Locale.ENGLISH
        );

        type = type.replace("_", "")
                   .replace("-", "")
                   .replace("/", "")
                   .replace(" ", "");

        if (type.equals("mcq")
                || type.equals("multiplechoice")
                || type.equals("multiplechoicequestion")) {

            return "mcq";
        }

        if (type.equals("truefalse")
                || type.equals("trueorfalse")
                || type.equals("truefalsequestion")) {

            return "truefalse";
        }

        if (type.equals("shortanswer")
                || type.equals("essay")
                || type.equals("shortanswerquestion")) {

            return "short";
        }

        return "unknown";
    }

    // ==================== Display Question ====================

    private void showQuestion(int index) {

        if (index < 0 || index >= questionIds.size()) {
            return;
        }

        currentQuestionIndex = index;

        int questionId = questionIds.get(index);

        String type = getQuestionType(questionId);

        if (type.equals("unknown")) {
            showError(
                    "Unsupported question type: "
                    + questionTypes.get(questionId)
            );
            return;
        }

        // Display question number
        jLabel6.setText(
          "Question " + (index + 1)
             + " of " + questionIds.size()
        );

         // Display question text
       lblCounter.setText(
            "<html><body style='width:760px'>"
                + questionTexts.get(index)
             + "</body></html>"
       );

        jButton1.setEnabled(index > 0);
        jButton3.setEnabled(index < questionIds.size() - 1);

        choicesGroup.clearSelection();

        // Clear the answer area before displaying a question
        jPanel9.removeAll();

        if (type.equals("short")) {

            // Display Short Answer area
            answerTextArea.setText(
                    textAnswers.getOrDefault(questionId, "")
            );

            answerTextArea.setCaretPosition(0);

            jPanel9.setLayout(new java.awt.BorderLayout());

            jPanel9.add(
                    answerScrollPane,
                    java.awt.BorderLayout.CENTER
            );

        } else {

            // Display MCQ or True/False options
            java.util.List<Integer> ids = optionIds.get(questionId);
            java.util.List<String> texts = optionTexts.get(questionId);

            jPanel9.setLayout(
                    new java.awt.GridLayout(0, 1, 8, 8)
            );

            for (int i = 0; i < optionPanels.length; i++) {

    if (i < texts.size()) {

        optionPanels[i].setVisible(true);

        optionLabels[i].setText(texts.get(i));

        jPanel9.add(optionPanels[i]);

    } else {

        optionPanels[i].setVisible(false);
    }
}

            // Restore previously selected answer
            Integer selectedOption = selectedAnswers.get(questionId);

            if (selectedOption != null) {

                for (int i = 0; i < ids.size(); i++) {

                    if (ids.get(i).equals(selectedOption)) {
                        choices[i].setSelected(true);
                        break;
                    }
                }
            }
        }

        jPanel9.revalidate();
        jPanel9.repaint();
    }

    // ==================== Save Current Answer ====================

    private void saveCurrentAnswer() {

        if (questionIds.isEmpty()) {
            return;
        }

        int questionId = questionIds.get(currentQuestionIndex);

        String type = getQuestionType(questionId);

        if (type.equals("short")) {

            String answer = answerTextArea.getText().trim();

            if (answer.isEmpty()) {
                textAnswers.remove(questionId);
            } else {
                textAnswers.put(questionId, answer);
            }

            selectedAnswers.remove(questionId);

        } else {

            selectedAnswers.remove(questionId);
            textAnswers.remove(questionId);

            java.util.List<Integer> ids =
                    optionIds.get(questionId);

            for (int i = 0; i < choices.length && i < ids.size(); i++) {

                if (choices[i].isSelected()) {

                    selectedAnswers.put(
                            questionId,
                            ids.get(i)
                    );

                    break;
                }
            }
        }
    }

    // ==================== Next Question ====================

    private void nextQuestion() {

    if (submitted) {
        return;
    }

    saveCurrentAnswer();

    if (currentQuestionIndex < questionIds.size() - 1) {

        showQuestion(currentQuestionIndex + 1);

    } else {

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "This is the last question. Please click Submit to finish the quiz."
        );
    }
}

    // ==================== Previous Question ====================

    private void previousQuestion() {

        if (submitted) {
            return;
        }

        saveCurrentAnswer();

        if (currentQuestionIndex > 0) {
            showQuestion(currentQuestionIndex - 1);
        }
    }

    // ==================== Submit Quiz ====================

    private void submitQuiz(boolean timeExpired) {

        if (submitted) {
            return;
        }

        saveCurrentAnswer();

        int unanswered = 0;

        for (Integer questionId : questionIds) {

            String type = getQuestionType(questionId);

            boolean answered;

            if (type.equals("short")) {

                answered = textAnswers.containsKey(questionId);

            } else {

                answered = selectedAnswers.containsKey(questionId);
            }

            if (!answered) {
                unanswered++;
            }
        }

        if (!timeExpired) {

            String message;

            if (unanswered > 0) {

                message = "You have "
                        + unanswered
                        + " unanswered question(s).\n"
                        + "Do you want to submit anyway?";

            } else {

                message = "Are you sure you want to submit this quiz?";
            }

            int choice = javax.swing.JOptionPane.showConfirmDialog(
                    this,
                    message,
                    "Submit Quiz",
                    javax.swing.JOptionPane.YES_NO_OPTION
            );

            if (choice != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }
        }

        stopTimer();

        int resultId = saveResult();

        if (resultId <= 0) {

            showError(
                    "Could not save your quiz.\n"
                    + "Please contact the administrator."
            );

            return;
        }

        submitted = true;

        javax.swing.JOptionPane.showMessageDialog(
                this,
                timeExpired
                        ? "Time is over. Your quiz has been submitted."
                        : "Your quiz has been submitted successfully."
        );

        // Return to Student Dashboard
        new StudentDashboardDesign().setVisible(true);

        dispose();
    }

    // ==================== Save Result ====================

    private int saveResult() {

        java.sql.Connection con = connection();

        if (con == null) {
            return -1;
        }

        boolean oldAutoCommit = true;

        try {

            oldAutoCommit = con.getAutoCommit();

            con.setAutoCommit(false);

            // Insert result
            String resultSql =
                    "INSERT INTO Results "
                    + "(Student_id, Quiz_id, Score, Submission_date) "
                    + "VALUES (?, ?, ?, ?)";

            try (java.sql.PreparedStatement st =
                    con.prepareStatement(resultSql)) {

                st.setInt(1, studentId);
                st.setInt(2, quizId);
                st.setInt(3, 0);

                st.setString(
                        4,
                        new java.text.SimpleDateFormat(
                                "yyyy-MM-dd HH:mm:ss",
                                java.util.Locale.ENGLISH
                        ).format(new java.util.Date())
                );

                st.executeUpdate();
            }

            // Get inserted Result ID
            int resultId;

            try (java.sql.Statement st = con.createStatement();
                    java.sql.ResultSet rs =
                            st.executeQuery("SELECT last_insert_rowid()")) {

                if (!rs.next()) {
                    throw new java.sql.SQLException(
                            "Could not get the result ID."
                    );
                }

                resultId = rs.getInt(1);
            }

            // Save student answers
            String answerSql =
                    "INSERT INTO StudentAnswers "
                    + "(Result_id, Question_id, "
                    + "Selected_option_id, Answer_text) "
                    + "VALUES (?, ?, ?, ?)";

            try (java.sql.PreparedStatement st =
                    con.prepareStatement(answerSql)) {

                for (Integer questionId : questionIds) {

                    st.setInt(1, resultId);
                    st.setInt(2, questionId);

                    String type = getQuestionType(questionId);

                    if (type.equals("short")) {

                        st.setNull(
                                3,
                                java.sql.Types.INTEGER
                        );

                        String answer = textAnswers.get(questionId);

                        if (answer == null || answer.trim().isEmpty()) {

                            st.setNull(
                                    4,
                                    java.sql.Types.VARCHAR
                            );

                        } else {

                            st.setString(4, answer);
                        }

                    } else {

                        Integer optionId =
                                selectedAnswers.get(questionId);

                        if (optionId == null) {

                            st.setNull(
                                    3,
                                    java.sql.Types.INTEGER
                            );

                        } else {

                            st.setInt(3, optionId);
                        }

                        st.setNull(
                                4,
                                java.sql.Types.VARCHAR
                        );
                    }

                    st.addBatch();
                }

                st.executeBatch();
            }

            // Calculate objective score
            String scoreSql =
                    "SELECT IFNULL(SUM(q.Marks), 0) AS Total "
                    + "FROM StudentAnswers sa "
                    + "JOIN Questions q "
                    + "ON q.Question_id = sa.Question_id "
                    + "JOIN Options o "
                    + "ON o.Option_id = sa.Selected_option_id "
                    + "WHERE sa.Result_id = ? "
                    + "AND o.Is_correct = 1";

            int score = 0;

            try (java.sql.PreparedStatement st =
                    con.prepareStatement(scoreSql)) {

                st.setInt(1, resultId);

                try (java.sql.ResultSet rs = st.executeQuery()) {

                    if (rs.next()) {
                        score = rs.getInt("Total");
                    }
                }
            }

            // Update result score
            String updateSql =
                    "UPDATE Results SET Score = ? "
                    + "WHERE Result_id = ?";

            try (java.sql.PreparedStatement st =
                    con.prepareStatement(updateSql)) {

                st.setInt(1, score);
                st.setInt(2, resultId);

                st.executeUpdate();
            }

            // Commit all database operations
            con.commit();

            return resultId;

        } catch (java.sql.SQLException e) {

            e.printStackTrace();

            try {
                con.rollback();
            } catch (java.sql.SQLException rollbackError) {
                rollbackError.printStackTrace();
            }

            return -1;

        } finally {

            try {
                con.setAutoCommit(oldAutoCommit);
            } catch (java.sql.SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // ==================== Timer ====================

    private void startTimer() {

        lblTime1.setText(timeText(secondsLeft));

        countdown = new javax.swing.Timer(1000, e -> {

            if (submitted) {
                stopTimer();
                return;
            }

            secondsLeft--;

            if (secondsLeft <= 0) {

                secondsLeft = 0;

                lblTime1.setText("00:00");

                stopTimer();

                submitQuiz(true);

            } else {

                lblTime1.setText(timeText(secondsLeft));
            }
        });

        countdown.start();
    }

    private void stopTimer() {

        if (countdown != null) {
            countdown.stop();
        }
    }

    private String timeText(int seconds) {

        int minutes = seconds / 60;
        int remainingSeconds = seconds % 60;

        return String.format(
                "%02d:%02d",
                minutes,
                remainingSeconds
        );
    }

    // ==================== Error Message ====================

    private void showError(String message) {

        javax.swing.JOptionPane.showMessageDialog(
                this,
                message,
                "Quiz Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
}
