package com.onlinequizsystem.gui.Student;

public class StudentDashboardDesign extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(StudentDashboardDesign.class.getName());

    
public StudentDashboardDesign() {
    initComponents();

    if (!loadStudent()) {
        loggedInEmail = "";

        StudentLogin login = new StudentLogin();
        login.setLocationRelativeTo(null);
        login.setVisible(true);

        this.dispose();
        return;
    }

    loadQuizzes();
}

private boolean hasStudentTakenQuiz(int studentId, int quizId) {

    String sql =
            "SELECT 1 FROM Results "
            + "WHERE Student_id = ? AND Quiz_id = ? "
            + "LIMIT 1";

    try (java.sql.PreparedStatement st =
            connection().prepareStatement(sql)) {

        st.setInt(1, studentId);
        st.setInt(2, quizId);

        try (java.sql.ResultSet rs = st.executeQuery()) {
            return rs.next();
        }

    } catch (java.sql.SQLException e) {
        e.printStackTrace();

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Could not check previous quiz attempts.\n"
                + e.getMessage()
        );

        return true; // Do not open the quiz if checking fails
    }
}




    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBackground(new java.awt.Color(66, 0, 99));

        jLabel1.setFont(new java.awt.Font("Showcard Gothic", 0, 14)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Student Dashboard");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Online Quiz System");

        jPanel2.setBackground(new java.awt.Color(102, 0, 102));

        jButton1.setBackground(new java.awt.Color(66, 0, 99));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText(" Take Quiz");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setBackground(new java.awt.Color(66, 0, 99));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("LogOut");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setBackground(new java.awt.Color(66, 0, 99));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Quiz Result");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(17, Short.MAX_VALUE)))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(99, 99, 99)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(368, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(123, 123, 123)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(440, Short.MAX_VALUE)))
        );

        jTable1.setBackground(new java.awt.Color(243, 234, 251));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "CourseName", "QuizName", "Teacher", "Duration"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel2.setFont(new java.awt.Font("Showcard Gothic", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText(" Welcome back");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Choose a quiz to start your attempt");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 715, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(418, 418, 418)))))
                .addGap(0, 151, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(118, 118, 118)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
int selectedRow = jTable1.getSelectedRow();

    if (selectedRow == -1) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Please select a quiz first."
        );
        return;
    }

    int modelRow = jTable1.convertRowIndexToModel(selectedRow);

    if (modelRow < 0 || modelRow >= quizIds.size()) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Invalid quiz selection."
        );
        return;
    }

    int selectedQuizId = quizIds.get(modelRow);

    // Check if the student has already taken this quiz
    if (hasStudentTakenQuiz(studentId, selectedQuizId)) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "You have already taken this quiz. You cannot take it again."
        );
        return; // Stay on the dashboard
    }

    // Open quiz only if the student has not taken it
    TakeQuizPage quizPage = new TakeQuizPage(studentId, selectedQuizId);
    quizPage.setLocationRelativeTo(null);
    quizPage.setVisible(true);

    this.dispose();

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed


    int choice = javax.swing.JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Logout",
            javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (choice == javax.swing.JOptionPane.YES_OPTION) {

        loggedInEmail = "";

        new StudentLogin().setVisible(true);

        this.dispose();
    }

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
       if (studentId <= 0) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Student information is not available. Please login again."
        );
        return;
    }

    javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(
                    new Object[][]{},
                    new String[]{
                        "Result ID",
                        "Quiz Name",
                        "Course Name",
                        "Score",
                        "Submission Date"
                    }
            ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    // Get the results that belong to the logged-in student
    String sql =
    "SELECT r.Result_id, q.Title, c.Course_name, " +
    "r.Score, r.Submission_date " +
    "FROM Results r " +
    "JOIN Quizzes q ON q.Quiz_id = r.Quiz_id " +
    "JOIN Courses c ON c.Course_id = q.Course_id " +
    "WHERE r.Student_id = ? " +
    "ORDER BY r.Submission_date DESC";

    try (java.sql.PreparedStatement st =
            connection().prepareStatement(sql)) {

        st.setInt(1, studentId);

        try (java.sql.ResultSet rs = st.executeQuery()) {

            while (rs.next()) {
    model.addRow(new Object[]{
        rs.getInt("Result_id"),
        rs.getString("Title"),
        rs.getString("Course_name"),
        rs.getDouble("Score"),
        rs.getString("Submission_date")
    });
}
        }

    } catch (java.sql.SQLException e) {
        e.printStackTrace();

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Could not load quiz results.\n" + e.getMessage()
        );
        return;
    }

    if (model.getRowCount() == 0) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "You have no quiz results yet."
        );
        return;
    }

    javax.swing.JTable resultsTable = new javax.swing.JTable(model);
    resultsTable.setRowHeight(30);
    resultsTable.setSelectionMode(
            javax.swing.ListSelectionModel.SINGLE_SELECTION
    );

    // Hide Result ID column
    resultsTable.getColumnModel().getColumn(0).setMinWidth(0);
    resultsTable.getColumnModel().getColumn(0).setMaxWidth(0);
    resultsTable.getColumnModel().getColumn(0).setWidth(0);

    javax.swing.JScrollPane scrollPane =
            new javax.swing.JScrollPane(resultsTable);

    javax.swing.JButton viewButton =
            new javax.swing.JButton("View Selected Result");

    javax.swing.JButton closeButton =
            new javax.swing.JButton("Close");

    javax.swing.JPanel buttonPanel = new javax.swing.JPanel();
    buttonPanel.add(viewButton);
    buttonPanel.add(closeButton);

    javax.swing.JDialog dialog =
            new javax.swing.JDialog(this, "Quiz Results", true);

    dialog.setLayout(new java.awt.BorderLayout(10, 10));
    dialog.add(scrollPane, java.awt.BorderLayout.CENTER);
    dialog.add(buttonPanel, java.awt.BorderLayout.SOUTH);

    viewButton.addActionListener(e -> {

        int selectedRow = resultsTable.getSelectedRow();

        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(
                    dialog,
                    "Please select a result first."
            );
            return;
        }

        int modelRow =
                resultsTable.convertRowIndexToModel(selectedRow);

        int selectedResultId =
                (int) model.getValueAt(modelRow, 0);

        dialog.dispose();

        QuizResult resultPage =
                new QuizResult(studentId, selectedResultId);

        resultPage.setLocationRelativeTo(null);
        resultPage.setVisible(true);
    });

    closeButton.addActionListener(e -> dialog.dispose());

    dialog.setSize(750, 350);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);

    }//GEN-LAST:event_jButton3ActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new StudentDashboardDesign().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

public static String loggedInEmail = "";

private int studentId = -1;
private String studentName = "";

private final java.util.List<Integer> quizIds =
        new java.util.ArrayList<>();

// ==================== Database Connection ====================

private java.sql.Connection connection() {
    return com.onlinequizsystem.database.DatabaseConnection
            .getInstance().getConnection();
}

// ==================== Load Student ====================


private boolean loadStudent() {

    if (loggedInEmail == null || loggedInEmail.trim().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Student email was not found. Please login again."
        );
        return false;
    }

    String sql =
            "SELECT User_id, Name FROM Users "
            + "WHERE LOWER(TRIM(Email)) = ? "
            + "AND LOWER(TRIM(Role)) = 'student'";

    try (java.sql.PreparedStatement st =
            connection().prepareStatement(sql)) {

        st.setString(
                1,
                loggedInEmail.trim().toLowerCase(java.util.Locale.ENGLISH)
        );

        try (java.sql.ResultSet rs = st.executeQuery()) {

            if (rs.next()) {
                studentId = rs.getInt("User_id");
                studentName = rs.getString("Name");

                jLabel2.setText("Welcome back, " + studentName + "!");
                jLabel3.setText("Choose a quiz to start your attempt");

                return true;

            } else {
                studentId = -1;

                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Student account was not found. Please login again."
                );

                return false;
            }
        }

    } catch (java.sql.SQLException e) {
        e.printStackTrace();

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Could not load student information.\n" + e.getMessage()
        );

        return false;
    }
}


// ==================== Load Quizzes ====================

private void loadQuizzes() {

    javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(
                    new Object[][]{},
                    new String[]{
                        "Quiz Name",
                        "Course Name",
                        "Questions",
                        "Duration"
                    }
            ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    jTable1.setModel(model);
    jTable1.setRowHeight(35);

    jTable1.setSelectionMode(
            javax.swing.ListSelectionModel.SINGLE_SELECTION
    );

    jTable1.getTableHeader().setReorderingAllowed(false);

    jTable1.getTableHeader().setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13)
    );

    quizIds.clear();

    if (studentId <= 0) {
        return;
    }

    String sql =
            "SELECT DISTINCT q.Quiz_id, q.Title, "
            + "c.Course_name, q.Duration, "
            + "(SELECT COUNT(*) FROM Questions "
            + "WHERE Quiz_id = q.Quiz_id) AS Question_count "
            + "FROM Quizzes q "
            + "JOIN Courses c ON c.Course_id = q.Course_id "
            + "JOIN Enrollments e ON e.Course_id = q.Course_id "
            + "WHERE e.Student_id = ? "
            + "ORDER BY c.Course_name, q.Title";

    try (java.sql.PreparedStatement st =
            connection().prepareStatement(sql)) {

        st.setInt(1, studentId);

        try (java.sql.ResultSet rs = st.executeQuery()) {

            while (rs.next()) {

                int quizId = rs.getInt("Quiz_id");

                quizIds.add(quizId);

                model.addRow(new Object[]{
                    rs.getString("Title"),
                    rs.getString("Course_name"),
                    rs.getInt("Question_count"),
                    rs.getInt("Duration") + " min"
                });
            }
        }

        if (quizIds.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "There are no quizzes available for your enrolled courses."
            );
        }

    } catch (java.sql.SQLException e) {
        e.printStackTrace();

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Could not load quizzes.\n" + e.getMessage()
        );
    }
}
}