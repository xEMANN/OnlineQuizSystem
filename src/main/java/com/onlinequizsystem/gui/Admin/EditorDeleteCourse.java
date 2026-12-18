package com.onlinequizsystem.gui.Admin;
import com.onlinequizsystem.gui.Teacher.ManageCourses;
import com.onlinequizsystem.Factory.User;
import com.onlinequizsystem.Factory.UserFactory;
import com.onlinequizsystem.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

public class EditorDeleteCourse extends javax.swing.JFrame {

    private final User adminUser = UserFactory.createUser("Admin");

    private Map<String, Integer> teacherIds = new HashMap<>();
    private Map<String, Integer> courseIds = new HashMap<>();

    private ManageCourses manageCourses;
    private AdminDashboard adminDashboard;

    private int selectedCourseId = -1;
    private boolean loadingCourse = false;

    public EditorDeleteCourse() {

        initComponents();

        setTitle("Edit / Delete Course");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        loadTeachers();
        loadCourses();

        jComboBox1.addActionListener(evt -> {
            if (!loadingCourse) {
                loadSelectedCourse();
            }
        });
    }

    public EditorDeleteCourse(AdminDashboard dashboard) {
        this();
        this.adminDashboard = dashboard;
    }

    public EditorDeleteCourse(ManageCourses manageCourses) {
        this();
        this.manageCourses = manageCourses;
    }

private void loadTeachers() {

    cmbTeacher.removeAllItems();
    teacherIds.clear();

    String sql =
            "SELECT User_id, Name FROM Users " +
            "WHERE LOWER(TRIM(Role)) = 'teacher' " +
            "ORDER BY Name";

    try {
        Connection con = DatabaseConnection.getInstance().getConnection();
        if (con == null) {
    JOptionPane.showMessageDialog(this, "Database connection failed.");
    return;
}

        try (PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                int id = rs.getInt("User_id");
                String name = rs.getString("Name");

                String display = name + " (ID: " + id + ")";

                cmbTeacher.addItem(display);
                teacherIds.put(display, id);
            }
        }

        cmbTeacher.setSelectedIndex(-1);

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "Error loading teachers: " + e.getMessage()
        );
        e.printStackTrace();
    }
}

private void loadCourses() {

    loadingCourse = true;

    jComboBox1.removeAllItems();
    courseIds.clear();

    String sql =
            "SELECT Course_id, Course_name " +
            "FROM Courses ORDER BY Course_name";

    try {
        Connection con = DatabaseConnection.getInstance().getConnection();
        if (con == null) {
    JOptionPane.showMessageDialog(this, "Database connection failed.");
    return;
}

        try (PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                int id = rs.getInt("Course_id");
                String name = rs.getString("Course_name");

                String display = name + " (ID: " + id + ")";

                jComboBox1.addItem(display);
                courseIds.put(display, id);
            }
        }

        jComboBox1.setSelectedIndex(-1);

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "Error loading courses: " + e.getMessage()
        );
        e.printStackTrace();
    } finally {
        loadingCourse = false;
    }
}

private void loadSelectedCourse() {

    String selected = (String) jComboBox1.getSelectedItem();

    if (selected == null) {
        selectedCourseId = -1;
        clearCourseFields();
        return;
    }

    Integer courseId = courseIds.get(selected);

    if (courseId == null) {
        return;
    }

    String sql =
            "SELECT Course_name, Description, Teacher_id " +
            "FROM Courses WHERE Course_id = ?";

    try {
        Connection con = DatabaseConnection.getInstance().getConnection();
        if (con == null) {
    JOptionPane.showMessageDialog(this, "Database connection failed.");
    return;
}

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, courseId);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    selectedCourseId = courseId;

                    jTextField2.setText(rs.getString("Course_name"));
                    jTextField1.setText(rs.getString("Description"));

                    int teacherId = rs.getInt("Teacher_id");

                    cmbTeacher.setSelectedIndex(-1);

                    for (Map.Entry<String, Integer> entry : teacherIds.entrySet()) {

                        if (entry.getValue() == teacherId) {
                            cmbTeacher.setSelectedItem(entry.getKey());
                            break;
                        }
                    }

                } else {
                    selectedCourseId = -1;
                    clearCourseFields();
                }
            }
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "Error loading course details: " + e.getMessage()
        );
        e.printStackTrace();
    }
}

private void clearCourseFields() {
    jTextField1.setText("");
    jTextField2.setText("");
    cmbTeacher.setSelectedIndex(-1);
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel6 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        cmbTeacher = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(66, 0, 99));

        jLabel1.setFont(new java.awt.Font("Showcard Gothic", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("          Edit Course");

        jLabel2.setBackground(new java.awt.Color(153, 0, 153));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Edit a course");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(445, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(394, 394, 394))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(493, 493, 493))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, -1));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jPanel5.setBackground(new java.awt.Color(66, 0, 99));

        jLabel10.setFont(new java.awt.Font("Showcard Gothic", 1, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("          Add Course");

        jLabel11.setBackground(new java.awt.Color(153, 0, 153));
        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Create a new course");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap(445, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(394, 394, 394))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(465, 465, 465))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel11)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(243, 234, 251));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fluent-emoji-high-contrast-open-book-64.png"))); // NOI18N

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(153, 0, 153));
        jLabel3.setText("Course Details");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Enter the course information below");

        jSeparator1.setBackground(new java.awt.Color(153, 0, 153));
        jSeparator1.setForeground(new java.awt.Color(153, 0, 153));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(153, 0, 153));
        jLabel6.setText("Course Name");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(153, 0, 153));
        jLabel7.setText("Course Description");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(153, 0, 153));
        jLabel8.setText("Teacher");

        jButton1.setBackground(new java.awt.Color(66, 0, 99));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Delete Course");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setBackground(new java.awt.Color(66, 0, 99));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Cancel");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        cmbTeacher.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbTeacher.addActionListener(this::cmbTeacherActionPerformed);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(153, 0, 153));
        jLabel9.setText("Course ");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jButton5.setBackground(new java.awt.Color(66, 0, 99));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Update Course");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(88, 88, 88)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(jButton5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton1)
                        .addGap(132, 132, 132)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel5))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel6)
                            .addComponent(jTextField2)
                            .addComponent(cmbTeacher, 0, 265, Short.MAX_VALUE)
                            .addComponent(jLabel8))))
                .addGap(118, 118, 118))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 792, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel5)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbTeacher, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(54, 54, 54))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 830, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(133, 133, 133))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 80, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 714, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbTeacherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTeacherActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTeacherActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
 if (!adminUser.canDeleteCourse()) {
    JOptionPane.showMessageDialog(this, "Access Denied!");
    return;
}

    // Check selected course
    if (selectedCourseId == -1) {
        JOptionPane.showMessageDialog(this, "Please select a course first.");
        return;
    }

    // Confirm deletion
    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Deleting this course will permanently delete:\n"
            + "- All quizzes belonging to this course\n"
            + "- All questions and options\n"
            + "- All student results and answers\n"
            + "- All student enrollments\n\n"
            + "Are you sure you want to continue?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    Connection con = null;
    boolean oldAutoCommit = true;

    try {

        con = com.onlinequizsystem.database.DatabaseConnection
                .getInstance().getConnection();

        oldAutoCommit = con.getAutoCommit();
        con.setAutoCommit(false);

        // 1. Delete student answers belonging to results of this course
        String deleteAnswers =
                "DELETE FROM StudentAnswers "
                + "WHERE Result_id IN ("
                + "SELECT Result_id FROM Results "
                + "WHERE Quiz_id IN ("
                + "SELECT Quiz_id FROM Quizzes WHERE Course_id = ?"
                + "))";

        try (PreparedStatement ps = con.prepareStatement(deleteAnswers)) {
            ps.setInt(1, selectedCourseId);
            ps.executeUpdate();
        }

        // 2. Delete student results
        String deleteResults =
                "DELETE FROM Results "
                + "WHERE Quiz_id IN ("
                + "SELECT Quiz_id FROM Quizzes WHERE Course_id = ?"
                + ")";

        try (PreparedStatement ps = con.prepareStatement(deleteResults)) {
            ps.setInt(1, selectedCourseId);
            ps.executeUpdate();
        }

        // 3. Delete options belonging to questions of this course
        String deleteOptions =
                "DELETE FROM Options "
                + "WHERE Question_id IN ("
                + "SELECT Question_id FROM Questions "
                + "WHERE Quiz_id IN ("
                + "SELECT Quiz_id FROM Quizzes WHERE Course_id = ?"
                + "))";

        try (PreparedStatement ps = con.prepareStatement(deleteOptions)) {
            ps.setInt(1, selectedCourseId);
            ps.executeUpdate();
        }

        // 4. Delete questions
        String deleteQuestions =
                "DELETE FROM Questions "
                + "WHERE Quiz_id IN ("
                + "SELECT Quiz_id FROM Quizzes WHERE Course_id = ?"
                + ")";

        try (PreparedStatement ps = con.prepareStatement(deleteQuestions)) {
            ps.setInt(1, selectedCourseId);
            ps.executeUpdate();
        }

        // 5. Delete quizzes
        String deleteQuizzes =
                "DELETE FROM Quizzes WHERE Course_id = ?";

        try (PreparedStatement ps = con.prepareStatement(deleteQuizzes)) {
            ps.setInt(1, selectedCourseId);
            ps.executeUpdate();
        }

        // 6. Delete student enrollments
        String deleteEnrollments =
                "DELETE FROM Enrollments WHERE Course_id = ?";

        try (PreparedStatement ps = con.prepareStatement(deleteEnrollments)) {
            ps.setInt(1, selectedCourseId);
            ps.executeUpdate();
        }

        // 7. Delete course
        String deleteCourse =
                "DELETE FROM Courses WHERE Course_id = ?";

        int deletedRows;

        try (PreparedStatement ps = con.prepareStatement(deleteCourse)) {
            ps.setInt(1, selectedCourseId);
            deletedRows = ps.executeUpdate();
        }

        if (deletedRows == 0) {
            throw new SQLException("Course was not found.");
        }

        // Commit all deletions
        con.commit();

        JOptionPane.showMessageDialog(
                this,
                "Course and all its related data deleted successfully!"
        );

        // Clear selected course
        selectedCourseId = -1;

        jTextField1.setText("");
        jTextField2.setText("");
        cmbTeacher.setSelectedIndex(-1);

        // Refresh courses list
        loadCourses();

        if (manageCourses != null) {
            manageCourses.refreshCourses();
        }

    } catch (SQLException e) {

        // Rollback if any deletion fails
        if (con != null) {
            try {
                con.rollback();
            } catch (SQLException rollbackError) {
                rollbackError.printStackTrace();
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Error deleting course. No changes were saved.\n"
                + e.getMessage(),
                "Delete Error",
                JOptionPane.ERROR_MESSAGE
        );

        e.printStackTrace();

    } finally {

        if (con != null) {
            try {
                con.setAutoCommit(oldAutoCommit);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (adminDashboard != null) {
        adminDashboard.setLocationRelativeTo(null);
        adminDashboard.setVisible(true);

    } else if (manageCourses != null) {
        manageCourses.setLocationRelativeTo(null);
        manageCourses.setVisible(true);
    }

    this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
         if (!adminUser.canEditCourse()) {
    JOptionPane.showMessageDialog(this, "Access Denied!");
    return;
}

    if (selectedCourseId == -1) {
        JOptionPane.showMessageDialog(this, "Please select a course first.");
        return;
    }

    String courseName = jTextField2.getText().trim();
    String description = jTextField1.getText().trim();
    String selectedTeacher = (String) cmbTeacher.getSelectedItem();

    if (courseName.isEmpty() || description.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in all course details.");
        return;
    }

    if (selectedTeacher == null) {
        JOptionPane.showMessageDialog(this, "Please select a teacher.");
        return;
    }

    Integer teacherId = teacherIds.get(selectedTeacher);

    if (teacherId == null) {
        JOptionPane.showMessageDialog(this, "Invalid teacher selection.");
        return;
    }

    String sql =
            "UPDATE Courses SET Course_name = ?, " +
            "Description = ?, Teacher_id = ? " +
            "WHERE Course_id = ?";

    try {
        Connection con = DatabaseConnection.getInstance().getConnection();

        try (PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, courseName);
            stmt.setString(2, description);
            stmt.setInt(3, teacherId);
            stmt.setInt(4, selectedCourseId);

            int rows = stmt.executeUpdate();

            if (rows > 0) {

                JOptionPane.showMessageDialog(this, "Course updated successfully!");

                int updatedId = selectedCourseId;

                loadCourses();

                String updatedDisplay = courseName + " (ID: " + updatedId + ")";

                jComboBox1.setSelectedItem(updatedDisplay);

                loadSelectedCourse();

                if (manageCourses != null) {
                    manageCourses.refreshCourses();
                }

            } else {
                JOptionPane.showMessageDialog(this, "Course was not found.");
            }
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "Error updating course: " + e.getMessage()
        );
        e.printStackTrace();
    }
    }//GEN-LAST:event_jButton5ActionPerformed
public static void main(String[] args) {

    java.awt.EventQueue.invokeLater(() -> {

        EditorDeleteCourse form = new EditorDeleteCourse();

        form.setLocationRelativeTo(null);
        form.setVisible(true);
    });
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbTeacher;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton5;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}

