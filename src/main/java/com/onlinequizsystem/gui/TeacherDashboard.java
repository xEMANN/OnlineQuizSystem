package com.onlinequizsystem.gui;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class TeacherDashboard extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TeacherDashboard.class.getName());

private int teacherId;

public TeacherDashboard(int teacherId) {
    initComponents();
    this.teacherId = teacherId;
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblSystem = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        btnMyStudents = new javax.swing.JButton();
        btnManageCourses = new javax.swing.JButton();
        btnManageQuizzes = new javax.swing.JButton();
        btnViewResults1 = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setMinimumSize(new java.awt.Dimension(1102, 700));
        setPreferredSize(new java.awt.Dimension(1102, 700));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlHeader.setBackground(new java.awt.Color(153, 0, 153));

        lblSystem.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblSystem.setForeground(new java.awt.Color(255, 255, 255));
        lblSystem.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblSystem.setText("Online Quiz System");

        lblWelcome.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblWelcome.setForeground(new java.awt.Color(255, 255, 255));
        lblWelcome.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblWelcome.setText("Welcome, Teacher!");

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(255, 255, 255));
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblSubtitle.setText("Manage your courses, students and quizzes.");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlHeaderLayout.createSequentialGroup()
                        .addGap(454, 454, 454)
                        .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblWelcome)
                            .addGroup(pnlHeaderLayout.createSequentialGroup()
                                .addComponent(lblSystem, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(pnlHeaderLayout.createSequentialGroup()
                        .addGap(414, 414, 414)
                        .addComponent(lblSubtitle)))
                .addContainerGap())
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(lblSystem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblWelcome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSubtitle)
                .addGap(18, 18, 18))
        );

        getContentPane().add(pnlHeader, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1102, -1));

        btnMyStudents.setBackground(new java.awt.Color(153, 0, 153));
        btnMyStudents.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnMyStudents.setForeground(new java.awt.Color(255, 255, 255));
        btnMyStudents.setText("<html><div style='text-align:center'><b style='font-size:18px'>My Students</b><br>Manage enrolled students</div></html>");
        btnMyStudents.setBorderPainted(false);
        btnMyStudents.setFocusPainted(false);
        btnMyStudents.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnMyStudents.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnMyStudents.addActionListener(this::btnMyStudentsActionPerformed);
        getContentPane().add(btnMyStudents, new org.netbeans.lib.awtextra.AbsoluteConstraints(73, 208, 408, 128));

        btnManageCourses.setBackground(new java.awt.Color(153, 0, 153));
        btnManageCourses.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnManageCourses.setForeground(new java.awt.Color(255, 255, 255));
        btnManageCourses.setText("<html><div style='text-align:center'><b style='font-size:18px'>Manage Courses</b><br>Add and manage courses</div></html>");
        btnManageCourses.setBorderPainted(false);
        btnManageCourses.setFocusPainted(false);
        btnManageCourses.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnManageCourses.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnManageCourses.addActionListener(this::btnManageCoursesActionPerformed);
        getContentPane().add(btnManageCourses, new org.netbeans.lib.awtextra.AbsoluteConstraints(73, 468, 408, 134));

        btnManageQuizzes.setBackground(new java.awt.Color(153, 0, 153));
        btnManageQuizzes.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnManageQuizzes.setForeground(new java.awt.Color(255, 255, 255));
        btnManageQuizzes.setText("<html><div style='text-align:center'><b style='font-size:18px'>Manage Quizzes</b><br>Create and edit quizzes</div></html>");
        btnManageQuizzes.setBorderPainted(false);
        btnManageQuizzes.setFocusPainted(false);
        btnManageQuizzes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnManageQuizzes.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnManageQuizzes.addActionListener(this::btnManageQuizzesActionPerformed);
        getContentPane().add(btnManageQuizzes, new org.netbeans.lib.awtextra.AbsoluteConstraints(595, 208, 431, 128));

        btnViewResults1.setBackground(new java.awt.Color(153, 0, 153));
        btnViewResults1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnViewResults1.setForeground(new java.awt.Color(255, 255, 255));
        btnViewResults1.setText("<html><div style='text-align:center'><b style='font-size:18px'>View Results</b><br>Check student results</div></html>");
        btnViewResults1.setBorderPainted(false);
        btnViewResults1.setFocusPainted(false);
        btnViewResults1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnViewResults1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnViewResults1.addActionListener(this::btnViewResults1ActionPerformed);
        getContentPane().add(btnViewResults1, new org.netbeans.lib.awtextra.AbsoluteConstraints(595, 468, 431, 134));

        btnLogout.setBackground(new java.awt.Color(153, 0, 153));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setIcon(new javax.swing.ImageIcon("C:\\Users\\ECC\\Documents\\NetBeansProjects\\OnlineQuizSystem\\src\\main\\resources\\images\\log-out.png")); // NOI18N
        btnLogout.setText("Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);
        getContentPane().add(btnLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 630, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMyStudentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMyStudentsActionPerformed
        
    }//GEN-LAST:event_btnMyStudentsActionPerformed

    private void btnManageCoursesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnManageCoursesActionPerformed
        ManageCourses manageCourses = new ManageCourses(teacherId);
    manageCourses.setLocationRelativeTo(null);
    manageCourses.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_btnManageCoursesActionPerformed

    private void btnManageQuizzesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnManageQuizzesActionPerformed
        javax.swing.JOptionPane.showMessageDialog(this, "Manage Quizzes is not connected yet.");
    }//GEN-LAST:event_btnManageQuizzesActionPerformed

    private void btnViewResults1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewResults1ActionPerformed
          ViewResultsForm2 resultsForm =
            new ViewResultsForm2(teacherId);

           resultsForm.setLocationRelativeTo(null);
           resultsForm.setVisible(true);

             this.dispose();
    }//GEN-LAST:event_btnViewResults1ActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
    );

    if (choice == JOptionPane.YES_OPTION) {

        Home home = new Home();
        home.setLocationRelativeTo(null);
        home.setVisible(true);

        this.dispose();
    }
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void openManageCourses() {
        ManageCourses manageCourses = new ManageCourses(teacherId);
        manageCourses.setLocationRelativeTo(null);
        manageCourses.setVisible(true);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

    java.awt.EventQueue.invokeLater(() -> {
        new TeacherDashboard(0).setVisible(true);
    });

}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnManageCourses;
    private javax.swing.JButton btnManageQuizzes;
    private javax.swing.JButton btnMyStudents;
    private javax.swing.JButton btnViewResults1;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblSystem;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel pnlHeader;
    // End of variables declaration//GEN-END:variables
}
