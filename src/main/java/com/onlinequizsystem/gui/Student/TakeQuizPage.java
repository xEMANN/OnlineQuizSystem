package com.onlinequizsystem.gui.Student;
import com.onlinequizsystem.singleton.ScoreManager;
import com.onlinequizsystem.gui.Student.StudentDashboardDesign;
import javax.swing.JOptionPane;
import com.onlinequizsystem.singleton.QuizManager;
import com.onlinequizsystem.singleton.QuizSessionManager;
import com.onlinequizsystem.singleton.QuizSessionManager.QuizQuestion;
import com.onlinequizsystem.singleton.QuizSessionManager.QuizOption;
import com.onlinequizsystem.singleton.QuizSessionManager.StudentAnswer;

public class TakeQuizPage extends javax.swing.JFrame {
    
private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TakeQuizPage.class.getName());

   
public TakeQuizPage(int studentId, int quizId) {

    initComponents();

    this.studentId = studentId;
    this.quizId = quizId;
    
   

    setupUi();

    try {

        if (!session.isSessionActive()) {

            quizManager.startQuiz(
               connection(),
                studentId,
                 quizId
            );

        } else if (session.getStudentId() != studentId
                || session.getQuizId() != quizId) {

            showError("Another quiz session is already active.");
            dispose();
            return;
        }

        loadQuiz();

    } catch (java.sql.SQLException e) {

    e.printStackTrace();

    showError("Could not start quiz: " + e.getMessage());

    quizManager.finishQuiz();

    StudentDashboardDesign dashboard =
            new StudentDashboardDesign();

    dashboard.setLocationRelativeTo(null);
    dashboard.setVisible(true);

    dispose();
}
}



   
   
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
        jScrollPane1 = new javax.swing.JScrollPane();
        txtShortAnswer = new javax.swing.JTextArea();
        jPanel7 = new javax.swing.JPanel();
        jRadioButton3 = new javax.swing.JRadioButton();
        jLabel10 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jRadioButton2 = new javax.swing.JRadioButton();
        jLabel9 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jRadioButton4 = new javax.swing.JRadioButton();
        jLabel11 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jRadioButton1 = new javax.swing.JRadioButton();
        jLabel8 = new javax.swing.JLabel();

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

        txtShortAnswer.setColumns(20);
        txtShortAnswer.setRows(5);
        jScrollPane1.setViewportView(txtShortAnswer);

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
                .addComponent(jLabel10)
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
                .addComponent(jLabel9)
                .addContainerGap(126, Short.MAX_VALUE))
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
                .addComponent(jLabel11)
                .addContainerGap(124, Short.MAX_VALUE))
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
                .addComponent(jLabel8)
                .addContainerGap(125, Short.MAX_VALUE))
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

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(192, 192, 192)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(186, 186, 186))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel4Layout.createSequentialGroup()
                        .addGap(139, 139, 139)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(lblCounter, javax.swing.GroupLayout.PREFERRED_SIZE, 608, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 608, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 131, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblCounter, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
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
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 208, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(244, 244, 244)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTime1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(93, 93, 93))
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
                .addGap(36, 36, 36)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(63, Short.MAX_VALUE))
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
        submitQuiz(false);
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
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.JRadioButton jRadioButton4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCounter;
    private javax.swing.JLabel lblTime1;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTextArea txtShortAnswer;
    // End of variables declaration//GEN-END:variables

// ==================== QUIZ DATA ====================

private int studentId = -1;
private int quizId = -1;

private boolean submitted = false;

private final QuizSessionManager session =
        QuizSessionManager.getInstance();

private final QuizManager quizManager =
        QuizManager.getInstance();

private javax.swing.JRadioButton[] choices;
private javax.swing.JLabel[] optionLabels;
private javax.swing.JPanel[] optionPanels;

private javax.swing.ButtonGroup choicesGroup;

private javax.swing.Timer countdown;


// ==================== DATABASE CONNECTION ====================

private java.sql.Connection connection() {

    return com.onlinequizsystem.database.DatabaseConnection
            .getInstance().getConnection();
}


// ==================== SETUP UI ====================

private void setupUi() {

    setTitle("Take Quiz");
    setSize(1100, 700);
    setLocationRelativeTo(null);

    setDefaultCloseOperation(
            javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE
    );

    choices = new javax.swing.JRadioButton[]{
        jRadioButton1,
        jRadioButton2,
        jRadioButton3,
        jRadioButton4
    };

    optionLabels = new javax.swing.JLabel[]{
        jLabel8,
        jLabel9,
        jLabel10,
        jLabel11
    };

    optionPanels = new javax.swing.JPanel[]{
        jPanel5,
        jPanel6,
        jPanel7,
        jPanel8
    };

    choicesGroup = new javax.swing.ButtonGroup();

    for (int i = 0; i < choices.length; i++) {
        choicesGroup.add(choices[i]);
    }

    // Use the JTextArea already created in NetBeans
    txtShortAnswer.setLineWrap(true);
    txtShortAnswer.setWrapStyleWord(true);
    txtShortAnswer.setFont(
            new java.awt.Font("Segoe UI", 0, 15)
    );

    txtShortAnswer.setMargin(
            new java.awt.Insets(10, 10, 10, 10)
    );

    // Initially hide all answer components.
    for (javax.swing.JPanel panel : optionPanels) {
        panel.setVisible(false);
    }

    jScrollPane1.setVisible(false);

    jButton1.setEnabled(false);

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
    quizManager.finishQuiz();

    StudentDashboardDesign dashboard =
            new StudentDashboardDesign();

    dashboard.setLocationRelativeTo(null);
    dashboard.setVisible(true);

    dispose();
}
        }
    });
}


// ==================== LOAD QUIZ ====================

private void loadQuiz() {

    if (!session.isSessionActive()) {
        showError("No active quiz session found.");
        dispose();
        return;
    }

    if (session.getStudentId() != studentId
            || session.getQuizId() != quizId) {

        showError("Quiz session information does not match.");
        dispose();
        return;
    }

    lblTitle.setText(session.getQuizTitle());

    showQuestion(session.getCurrentIndex());

    startTimer();
}


// ==================== SHOW QUESTION ====================


private void showQuestion(int index) {

    java.util.List<QuizQuestion> questions =
            session.getQuestions();

    if (index < 0 || index >= questions.size()) {
        return;
    }

    session.setCurrentIndex(index);

    QuizQuestion question = questions.get(index);

    int questionId = question.getQuestionId();

    String type = session.getCurrentQuestionType();

    if (type.equals("unknown")) {
        showError("Unsupported question type: "
                + question.getQuestionType());
        return;
    }

    // Question number
    jLabel6.setText(
            "Question " + (index + 1)
            + " of " + questions.size()
    );

    // Question text
    lblCounter.setText(
            "<html><body style='width:600px'>"
            + question.getQuestionText()
            + "</body></html>"
    );

    // Navigation buttons
    jButton1.setEnabled(index > 0);
    jButton3.setEnabled(index < questions.size() - 1);

    // Clear old selection
    choicesGroup.clearSelection();
    txtShortAnswer.setText("");

    // Hide all answer components first
    for (javax.swing.JPanel panel : optionPanels) {
        panel.setVisible(false);
    }

    jScrollPane1.setVisible(false);

    StudentAnswer savedAnswer =
            session.getAnswer(questionId);

    // SHORT ANSWER
    if (type.equals("short")) {

        jScrollPane1.setVisible(true);

        if (savedAnswer != null
                && savedAnswer.getAnswerText() != null) {

            txtShortAnswer.setText(
                    savedAnswer.getAnswerText()
            );
        }

        txtShortAnswer.setCaretPosition(0);
    }

    // MCQ / TRUE FALSE
    else {

        java.util.List<QuizOption> options =
                question.getOptions();

        int requiredOptions =
                type.equals("truefalse") ? 2 : 4;

        // Validate exact number of options
        if (options.size() != requiredOptions) {

            showError(
                    type.equals("truefalse")
                    ? "True/False questions must have exactly 2 options."
                    : "Multiple Choice questions must have exactly 4 options."
            );

            return;
        }

        // Display required options
        for (int i = 0; i < requiredOptions; i++) {

    optionPanels[i].setVisible(true);

    optionLabels[i].setText(
            options.get(i).getOptionText()
    );
        }

        // Restore saved answer
        if (savedAnswer != null
                && savedAnswer.getSelectedOptionId() != null) {

            int selectedId =
                    savedAnswer.getSelectedOptionId();

            for (int i = 0; i < requiredOptions; i++) {

                if (options.get(i).getOptionId() == selectedId) {
                    choices[i].setSelected(true);
                    break;
                }
            }
        }
    }

    jPanel4.revalidate();
    jPanel4.repaint();
}



// ==================== SAVE CURRENT ANSWER ====================

private void saveCurrentAnswer() {

    QuizQuestion question = session.getCurrentQuestion();

    if (question == null) {
        return;
    }

    int questionId = question.getQuestionId();

    String type = session.getCurrentQuestionType();

    // Short Answer
    if (type.equals("short")) {

        session.saveTextAnswer(
                questionId,
                txtShortAnswer.getText()
        );

    } else {

        java.util.List<QuizOption> options =
                question.getOptions();

        boolean found = false;

        for (int i = 0;
                i < choices.length && i < options.size();
                i++) {

            if (choices[i].isSelected()) {

                session.saveSelectedOption(
                        questionId,
                        options.get(i).getOptionId()
                );

                found = true;
                break;
            }
        }

        if (!found) {
            session.saveSelectedOption(questionId, -1);
        }
    }
}


// ==================== NEXT QUESTION ====================

private void nextQuestion() {

    if (submitted) {
        return;
    }

    saveCurrentAnswer();

    if (quizManager.nextQuestion()) {
        showQuestion(quizManager.getCurrentQuestionIndex());
    }
}


// ==================== PREVIOUS QUESTION ====================

private void previousQuestion() {

    if (submitted) {
        return;
    }

    saveCurrentAnswer();

    if (quizManager.previousQuestion()) {
        showQuestion(quizManager.getCurrentQuestionIndex());
    }
}


// ==================== SUBMIT QUIZ ====================

private void submitQuiz(boolean timeExpired) {

    if (submitted || !session.isSessionActive()) {
        return;
    }

    saveCurrentAnswer();

    int unanswered = 0;

    for (QuizQuestion question : session.getQuestions()) {

        StudentAnswer answer =
                session.getAnswer(question.getQuestionId());

        boolean answered = false;

        if (answer != null) {

            if (normalizeQuestionType(question.getQuestionType())
                    .equals("short")) {

                String text = answer.getAnswerText();

                answered = text != null && !text.trim().isEmpty();

            } else {

                answered = answer.getSelectedOptionId() != null
        && answer.getSelectedOptionId() > 0;
            }
        }

        if (!answered) {
            unanswered++;
        }
    }

    if (!timeExpired) {

        String message;

        if (unanswered > 0) {
            message = "You have " + unanswered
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
            "Could not save your quiz. Please try again. "
            + "Your answers are still saved temporarily."
    );

    if (!timeExpired && session.getSecondsLeft() > 0) {
        startTimer();
    }

    return;
}

    submitted = true;

quizManager.finishQuiz();

javax.swing.JOptionPane.showMessageDialog(
        this,
        timeExpired
                ? "Time is over. Your quiz has been submitted."
                : "Your quiz has been submitted successfully."
);

new QuizResult(studentId, resultId).setVisible(true);

dispose();
}


// ==================== NORMALIZE QUESTION TYPE ====================

private String normalizeQuestionType(String type) {

    if (type == null) {
        return "unknown";
    }

    type = type.trim().toLowerCase(java.util.Locale.ENGLISH)
            .replace("_", "")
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


// ==================== SAVE RESULT ====================

private int saveResult() {

    java.sql.Connection con = connection();

    if (con == null) {
        return -1;
    }

    boolean oldAutoCommit = true;

    try {

        oldAutoCommit = con.getAutoCommit();
        con.setAutoCommit(false);

        // 1. Insert result
        String resultSql =
                "INSERT INTO Results "
                + "(Student_id, Quiz_id, Score, Submission_date) "
                + "VALUES (?, ?, ?, ?)";

        try (java.sql.PreparedStatement st =
                con.prepareStatement(resultSql)) {

            st.setInt(1, studentId);
            st.setInt(2, quizId);
            st.setDouble(3, 0);

            st.setString(
                    4,
                    new java.text.SimpleDateFormat(
                            "yyyy-MM-dd HH:mm:ss",
                            java.util.Locale.ENGLISH
                    ).format(new java.util.Date())
            );

            st.executeUpdate();
        }

        // 2. Get Result ID
        int resultId;

        try (java.sql.Statement st = con.createStatement();
             java.sql.ResultSet rs =
                     st.executeQuery("SELECT last_insert_rowid()")) {

            if (!rs.next()) {
                throw new java.sql.SQLException(
                        "Could not get Result ID."
                );
            }

            resultId = rs.getInt(1);
        }

        // 3. Save student answers
        String answerSql =
                "INSERT INTO StudentAnswers "
                + "(Result_id, Question_id, Selected_option_id, Answer_text) "
                + "VALUES (?, ?, ?, ?)";

        try (java.sql.PreparedStatement st =
                con.prepareStatement(answerSql)) {

            for (QuizQuestion question : session.getQuestions()) {

                int questionId = question.getQuestionId();

                StudentAnswer answer =
                        session.getAnswer(questionId);

                st.setInt(1, resultId);
                st.setInt(2, questionId);

                String type =
                        normalizeQuestionType(question.getQuestionType());

                if (type.equals("short")) {

                    st.setNull(3, java.sql.Types.INTEGER);

                    String text = answer == null
                            ? null
                            : answer.getAnswerText();

                    if (text == null || text.trim().isEmpty()) {
                        st.setNull(4, java.sql.Types.VARCHAR);
                    } else {
                        st.setString(4, text.trim());
                    }

                } else {

                    Integer optionId = answer == null
                            ? null
                            : answer.getSelectedOptionId();

                    if (optionId == null || optionId <= 0) {
                        st.setNull(3, java.sql.Types.INTEGER);
                    } else {
                        st.setInt(3, optionId);
                    }

                    st.setNull(4, java.sql.Types.VARCHAR);
                }

                st.addBatch();
            }

            st.executeBatch();
        }

        // 4. Calculate score
        ScoreManager.getInstance()
                .calculateAndUpdateScore(con, resultId);

        // 5. Commit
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


// ==================== TIMER ====================

private void startTimer() {

    stopTimer();

    if (!session.isSessionActive() || submitted) {
        return;
    }

    lblTime1.setText(timeText(session.getSecondsLeft()));

    countdown = new javax.swing.Timer(1000, e -> {

        if (submitted) {
            stopTimer();
            return;
        }

        session.decreaseTime();

        int remaining = session.getSecondsLeft();

        lblTime1.setText(timeText(remaining));

        if (remaining <= 0) {

            stopTimer();
            submitQuiz(true);
        }
    });

    countdown.start();
}


private void stopTimer() {

    if (countdown != null) {
        countdown.stop();
        countdown = null;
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


// ==================== ERROR MESSAGE ====================

private void showError(String message) {

    javax.swing.JOptionPane.showMessageDialog(
            this,
            message,
            "Quiz Error",
            javax.swing.JOptionPane.ERROR_MESSAGE
    );
}

}
