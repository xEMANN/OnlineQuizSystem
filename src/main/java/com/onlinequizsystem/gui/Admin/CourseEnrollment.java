package com.onlinequizsystem.gui.Admin;
import com.onlinequizsystem.gui.Teacher.ManageCourses;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import com.onlinequizsystem.Factory.User;
import com.onlinequizsystem.Factory.UserFactory;
import com.onlinequizsystem.database.DatabaseConnection;

public class CourseEnrollment extends javax.swing.JFrame {
    private final User adminUser = UserFactory.createUser("Admin");
   private Map<String, Integer> studentIds = new HashMap<>();
   private Map<String, Integer> courseIds = new HashMap<>();

   private ManageCourses manageCourses;
   
public CourseEnrollment() {
    initComponents();

    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    setLocationRelativeTo(null);

    loadStudents();
    loadCourses();
    loadEnrollments();
}

public CourseEnrollment(ManageCourses manageCourses) {
    this();
    this.manageCourses = manageCourses;
}


// ==================== Database Connection ====================

private Connection getConnection() {
    return DatabaseConnection.getInstance().getConnection();
}

// ==================== Load Students ====================

private void loadStudents() {

    cmbStudent.removeAllItems();
    studentIds.clear();

    String sql =
            "SELECT User_id, Name FROM Users "
            + "WHERE LOWER(TRIM(Role)) = 'student' "
            + "ORDER BY Name";

    try (PreparedStatement stmt = getConnection().prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            int id = rs.getInt("User_id");
            String name = rs.getString("Name");

            String displayName = name + " (ID: " + id + ")";

            cmbStudent.addItem(displayName);
            studentIds.put(displayName, id);
        }

        cmbStudent.setSelectedIndex(-1);

    } catch (SQLException e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Error loading students: " + e.getMessage()
        );
    }
}

// ==================== Load Courses ====================

private void loadCourses() {

    cmbCourse.removeAllItems();
    courseIds.clear();

    String sql =
            "SELECT Course_id, Course_name "
            + "FROM Courses ORDER BY Course_name";

    try (PreparedStatement stmt = getConnection().prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            int id = rs.getInt("Course_id");
            String name = rs.getString("Course_name");

            String displayName = name + " (ID: " + id + ")";

            cmbCourse.addItem(displayName);
            courseIds.put(displayName, id);
        }

        cmbCourse.setSelectedIndex(-1);

    } catch (SQLException e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Error loading courses: " + e.getMessage()
        );
    }
}

// ==================== Load Enrollments ====================

private void loadEnrollments() {

    javax.swing.table.DefaultTableModel model =
            new javax.swing.table.DefaultTableModel(
                    new Object[][]{},
                    new String[]{"Student", "Course"}
            ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    tblEnrollments.setModel(model);
    tblEnrollments.setRowHeight(30);

    String sql =
            "SELECT u.Name, c.Course_name "
            + "FROM Enrollments e "
            + "JOIN Users u ON e.Student_id = u.User_id "
            + "JOIN Courses c ON e.Course_id = c.Course_id "
            + "ORDER BY u.Name";

    try (PreparedStatement stmt = getConnection().prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            model.addRow(new Object[]{
                rs.getString("Name"),
                rs.getString("Course_name")
            });
        }

    } catch (SQLException e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Error loading enrollments: " + e.getMessage()
        );
    }
}

// ==================== Enroll Student ====================

private void enrollStudent() {
    
    if (!adminUser.canEnrollStudent()) {
    JOptionPane.showMessageDialog(this, "Access Denied!");
    return;
}

    String selectedStudent =
            (String) cmbStudent.getSelectedItem();

    String selectedCourse =
            (String) cmbCourse.getSelectedItem();

    if (selectedStudent == null || selectedCourse == null) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a student and a course."
        );

        return;
    }

    Integer studentId = studentIds.get(selectedStudent);
    Integer courseId = courseIds.get(selectedCourse);

    if (studentId == null || courseId == null) {

        JOptionPane.showMessageDialog(
                this,
                "Invalid student or course selection."
        );

        return;
    }

    String checkSql =
            "SELECT COUNT(*) FROM Enrollments "
            + "WHERE Student_id = ? AND Course_id = ?";

    try (PreparedStatement checkStmt =
            getConnection().prepareStatement(checkSql)) {

        checkStmt.setInt(1, studentId);
        checkStmt.setInt(2, courseId);

        try (ResultSet rs = checkStmt.executeQuery()) {

            if (rs.next() && rs.getInt(1) > 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "This student is already enrolled in this course."
                );

                return;
            }
        }

    } catch (SQLException e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Error checking enrollment: " + e.getMessage()
        );

        return;
    }

    String insertSql =
            "INSERT INTO Enrollments (Student_id, Course_id) "
            + "VALUES (?, ?)";

    try (PreparedStatement stmt =
            getConnection().prepareStatement(insertSql)) {

        stmt.setInt(1, studentId);
        stmt.setInt(2, courseId);

        stmt.executeUpdate();

        JOptionPane.showMessageDialog(
                this,
                "Student enrolled successfully!"
        );

        loadEnrollments();

        cmbStudent.setSelectedIndex(-1);
        cmbCourse.setSelectedIndex(-1);

    } catch (SQLException e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Error enrolling student: " + e.getMessage()
        );
    }
}



    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        btnEnroll = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        cmbStudent = new javax.swing.JComboBox<>();
        cmbCourse = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEnrollments = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(66, 0, 99));

        jLabel1.setFont(new java.awt.Font("Showcard Gothic", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Course Enrollment");

        jLabel2.setBackground(new java.awt.Color(153, 0, 153));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Assign students to courses");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(438, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(447, 447, 447))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(400, 400, 400))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, -1));

        jPanel3.setBackground(new java.awt.Color(243, 234, 251));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/fluent-emoji-high-contrast-open-book-64.png"))); // NOI18N

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(153, 0, 153));
        jLabel3.setText("Enrollment Details");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("Select student and course below");

        jSeparator1.setBackground(new java.awt.Color(153, 0, 153));
        jSeparator1.setForeground(new java.awt.Color(153, 0, 153));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(153, 0, 153));
        jLabel6.setText("Select Student");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(153, 0, 153));
        jLabel7.setText("Select Course");

        btnEnroll.setBackground(new java.awt.Color(66, 0, 99));
        btnEnroll.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEnroll.setForeground(new java.awt.Color(255, 255, 255));
        btnEnroll.setText("Enroll");
        btnEnroll.addActionListener(this::btnEnrollActionPerformed);

        btnBack.setBackground(new java.awt.Color(66, 0, 99));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Cancel");
        btnBack.addActionListener(this::btnBackActionPerformed);

        cmbStudent.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbStudent.addActionListener(this::cmbStudentActionPerformed);

        cmbCourse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cmbCourse.addActionListener(this::cmbCourseActionPerformed);

        tblEnrollments.setBackground(new java.awt.Color(102, 0, 102));
        tblEnrollments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Student", "Course"
            }
        ));
        jScrollPane1.setViewportView(tblEnrollments);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jSeparator1))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel5))
                        .addGap(0, 623, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(btnEnroll, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(cmbStudent, 0, 309, Short.MAX_VALUE)
                    .addComponent(cmbCourse, 0, 309, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47))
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
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(cmbStudent, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(17, 17, 17)
                        .addComponent(jLabel7)
                        .addGap(22, 22, 22)
                        .addComponent(cmbCourse, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnEnroll, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 243, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(93, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 130, 960, 520));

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

    private void cmbStudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbStudentActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbStudentActionPerformed

    private void btnEnrollActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEnrollActionPerformed
    enrollStudent();

    }//GEN-LAST:event_btnEnrollActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
         if (manageCourses != null) {
        manageCourses.setVisible(true);
    } else {
        new AdminDashboard().setVisible(true);
    }

    this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void cmbCourseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbCourseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbCourseActionPerformed
public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(() -> {
        CourseEnrollment form = new CourseEnrollment();
        form.setLocationRelativeTo(null);
        form.setVisible(true);
    });
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnEnroll;
    private javax.swing.JComboBox<String> cmbCourse;
    private javax.swing.JComboBox<String> cmbStudent;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable tblEnrollments;
    // End of variables declaration//GEN-END:variables
}

