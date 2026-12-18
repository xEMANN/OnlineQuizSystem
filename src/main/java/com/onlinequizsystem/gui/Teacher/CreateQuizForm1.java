package com.onlinequizsystem.gui.Teacher;
import com.onlinequizsystem.Factory.Question;
import com.onlinequizsystem.Factory.QuestionFactory;
import javax.swing.JOptionPane;
public class CreateQuizForm1 extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CreateQuizForm1.class.getName());
    private int teacherId;
    private final java.util.List<Question> quizQuestions =
        new java.util.ArrayList<>();


public CreateQuizForm1(int teacherId) {
    initComponents();

    this.teacherId = teacherId;

    // Remove the empty default rows from the table
    javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel) jTable1.getModel();

    model.setRowCount(0);

    loadCourses();
    updateQuestionType();

    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

    jComboBox1ActionPerformed(null);
    setLocationRelativeTo(null);
}

  
    private void loadCourses() {

    cmbCourse.removeAllItems();

    String sql =
        "SELECT Course_id, Course_name FROM Courses " +
        "WHERE Teacher_id = ? ORDER BY Course_name";

    try {

        java.sql.Connection con =
            com.onlinequizsystem.database.DatabaseConnection
                .getInstance().getConnection();
        
        if (con == null) {
    JOptionPane.showMessageDialog(
        this,
        "Database connection failed."
    );
    return;
}

        java.sql.PreparedStatement pst = con.prepareStatement(sql);

        pst.setInt(1, teacherId);

        java.sql.ResultSet rs = pst.executeQuery();

        while (rs.next()) {

            int courseId = rs.getInt("Course_id");
            String courseName = rs.getString("Course_name");

            cmbCourse.addItem(courseId + " - " + courseName);
        }

        rs.close();
        pst.close();

        cmbCourse.setSelectedIndex(-1);

        if (cmbCourse.getItemCount() == 0) {

            javax.swing.JOptionPane.showMessageDialog(
                this,
                "You don't have any courses yet."
            );
        }

    } catch (java.sql.SQLException e) {

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Error loading courses: " + e.getMessage()
        );
    }
}
    private void updateQuestionType() {

    // Get selected question type
    Object selected = jComboBox1.getSelectedItem();
    String type = (selected == null) ? "" : selected.toString().trim();

    // Remove the dash before the question type, if exists
    type = type.replaceFirst("^[\\-\\s]+", "");

    boolean isMCQ = type.equalsIgnoreCase("Multiple Choice");
    boolean isTF = type.equalsIgnoreCase("True / False");
    boolean isShort = type.equalsIgnoreCase("Short Answer");

    // ==============================
    // Option Labels
    // ==============================
    jLabel6.setVisible(isMCQ);   // Option A
    jLabel7.setVisible(isMCQ);   // Option B
    jLabel9.setVisible(isMCQ);   // Option C
    jLabel10.setVisible(isMCQ);  // Option D

    // ==============================
    // Option Text Fields
    // ==============================
    jTextField3.setVisible(isMCQ); // Option A
    jTextField6.setVisible(isMCQ); // Option B
    jTextField4.setVisible(isMCQ); // Option C
    jTextField5.setVisible(isMCQ); // Option D

    // ==============================
    // Correct Answer
    // ==============================
    jLabel12.setVisible(isMCQ || isTF);
    jComboBox2.setVisible(isMCQ || isTF);

    // ==============================
    // Model Answer
    // ==============================
    lblModelAnswer.setVisible(isShort);
    txtModelAnswer.setVisible(isShort);

    // ==============================
    // Correct Answer Choices
    // ==============================
    jComboBox2.removeAllItems();

    if (isMCQ) {
        jComboBox2.addItem("A");
        jComboBox2.addItem("B");
        jComboBox2.addItem("C");
        jComboBox2.addItem("D");
    } 
    else if (isTF) {
        jComboBox2.addItem("True");
        jComboBox2.addItem("False");
    }

    // Refresh the form
    revalidate();
    repaint();
}

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel6 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jPanel4 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        cmbCourse = new javax.swing.JComboBox<>();
        jLabel13 = new javax.swing.JLabel();
        txtDuration = new javax.swing.JTextField();
        lblModelAnswer = new javax.swing.JLabel();
        txtModelAnswer = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane1.setPreferredSize(new java.awt.Dimension(1100, 700));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        jPanel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jPanel2.setMinimumSize(new java.awt.Dimension(1100, 700));
        jPanel2.setPreferredSize(new java.awt.Dimension(1100, 700));

        jPanel1.setBackground(new java.awt.Color(66, 0, 99));
        jPanel1.setPreferredSize(new java.awt.Dimension(700, 1100));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Showcard Gothic", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Create New Quiz");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 10, 300, 40));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Duration (Minutes) :");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Subject:");

        jTextField2.addActionListener(this::jTextField2ActionPerformed);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- Multiple Choice", "- True / False", "- Short Answer" }));
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);

        jLabel4.setBackground(new java.awt.Color(102, 0, 153));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel4.setText("Question Type :");

        jSeparator2.setBackground(new java.awt.Color(204, 0, 204));
        jSeparator2.setForeground(new java.awt.Color(102, 0, 102));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel5.setText("Question :");

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("Option A");

        jTextField3.addActionListener(this::jTextField3ActionPerformed);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("Option B");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setText("Option C");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setText("Option D");

        jTextField4.addActionListener(this::jTextField4ActionPerformed);

        jButton1.setBackground(new java.awt.Color(102, 0, 102));
        jButton1.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Add Question");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jPanel3.setBackground(new java.awt.Color(66, 0, 99));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Add Question");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jLabel8)
                .addGap(0, 6, Short.MAX_VALUE))
        );

        jSeparator3.setBackground(new java.awt.Color(153, 0, 153));
        jSeparator3.setForeground(new java.awt.Color(153, 0, 153));

        jPanel4.setBackground(new java.awt.Color(66, 0, 99));
        jPanel4.setForeground(new java.awt.Color(255, 255, 255));

        jLabel11.setBackground(new java.awt.Color(204, 0, 153));
        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Questions List");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel11)
                .addContainerGap(65, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jTable1.setAutoCreateRowSorter(true);
        jTable1.setForeground(new java.awt.Color(51, 51, 51));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Question", " Type ", " Correct Answer"
            }
        ));
        jTable1.setShowGrid(true);
        jScrollPane4.setViewportView(jTable1);

        jButton2.setBackground(new java.awt.Color(102, 0, 102));
        jButton2.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setLabel("Save Quiz");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setBackground(new java.awt.Color(102, 0, 102));
        jButton3.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setLabel("Clear Fields");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel12.setText("Correct Answer");

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A", "B", "C", "D" }));
        jComboBox2.addActionListener(this::jComboBox2ActionPerformed);

        cmbCourse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setText("Quiz Title :");

        lblModelAnswer.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblModelAnswer.setText("Model Answer :");

        jButton4.setBackground(new java.awt.Color(102, 0, 102));
        jButton4.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Back To Dashboard");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1219, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 605, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(65, 65, 65)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(111, 111, 111)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbCourse, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(txtDuration, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(106, 106, 106)
                                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(5, 5, 5)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addGap(32, 32, 32)
                                .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(lblModelAnswer)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtModelAnswer, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel6))
                        .addGap(98, 98, 98)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(49, 49, 49)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addGap(18, 18, 18)
                                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 1239, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 1239, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDuration, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cmbCourse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(28, 28, 28)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel6))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel7)
                        .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel12)
                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(33, 33, 33)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtModelAnswer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblModelAnswer))
                .addGap(18, 18, 18)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(51, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        jTextField2.setText("");
    txtDuration.setText("");

    jTextArea1.setText("");

    jTextField3.setText("");
    jTextField6.setText("");
    jTextField4.setText("");
    jTextField5.setText("");

    txtModelAnswer.setText("");

    if (cmbCourse.getItemCount() > 0) {
        cmbCourse.setSelectedIndex(-1);
    }

    jComboBox1.setSelectedIndex(0);

    if (jComboBox2.getItemCount() > 0) {
        jComboBox2.setSelectedIndex(0);
    }

    // Clear displayed questions
    javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel) jTable1.getModel();

    model.setRowCount(0);

    // Clear stored questions
    quizQuestions.clear();

    javax.swing.JOptionPane.showMessageDialog(
            this,
            "All fields cleared successfully!"
    );
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
      

    String quizTitle = jTextField2.getText().trim();
    String durationText = txtDuration.getText().trim();

    Object selectedCourse = cmbCourse.getSelectedItem();

    javax.swing.table.DefaultTableModel model =
        (javax.swing.table.DefaultTableModel) jTable1.getModel();

    // Validate Quiz Title
    if (quizTitle.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Please enter Quiz Title."
        );
        return;
    }

    // Validate Course
    if (selectedCourse == null) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Please select a course."
        );
        return;
    }

    // Get Course ID
    int courseId;

    try {
        String courseItem = selectedCourse.toString();

        courseId = Integer.parseInt(
            courseItem.substring(0, courseItem.indexOf(" - "))
        );

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Invalid course selection."
        );
        return;
    }

    // Validate Duration
    int duration;

    try {
        duration = Integer.parseInt(durationText);

        if (duration <= 0) {
            throw new NumberFormatException();
        }

    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Duration must be a positive number."
        );
        return;
    }

    // Validate Questions
    if (quizQuestions.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(
            this, "Please add at least one question."
        );
        return;
    }

    java.sql.Connection con = null;

    try {

        con = com.onlinequizsystem.database.DatabaseConnection
                .getInstance().getConnection();

        if (con == null) {
            throw new java.sql.SQLException(
                "Database connection is unavailable."
            );
        }

        // Start transaction
        con.setAutoCommit(false);

        // 1. Insert Quiz
        String quizSQL =
            "INSERT INTO Quizzes (Title, Duration, Course_id, Status) "
            + "VALUES (?, ?, ?, ?)";

        try (java.sql.PreparedStatement quizPst =
                con.prepareStatement(quizSQL)) {

            quizPst.setString(1, quizTitle);
            quizPst.setInt(2, duration);
            quizPst.setInt(3, courseId);
            quizPst.setString(4, "Active");

            quizPst.executeUpdate();
        }

        // Get the new Quiz ID
        int quizId;

        try (java.sql.Statement stmt = con.createStatement();
             java.sql.ResultSet rs =
                 stmt.executeQuery("SELECT last_insert_rowid()")) {

            if (!rs.next()) {
                throw new java.sql.SQLException(
                    "Could not get Quiz ID."
                );
            }

            quizId = rs.getInt(1);
        }

        // 2. Insert Questions
        String questionSQL =
            "INSERT INTO Questions "
            + "(Quiz_id, Question_text, Question_type, Correct_answer) "
            + "VALUES (?, ?, ?, ?)";

        // 3. Insert Options
        String optionSQL =
            "INSERT INTO Options (Question_id, Option_text, Is_correct) "
            + "VALUES (?, ?, ?)";

        // Save all questions
        for (int i = 0; i < quizQuestions.size(); i++) {

            Question q = quizQuestions.get(i);

            String question = q.getQuestionText();
            String type = q.getQuestionType();

            String optionA = q.getOptionA();
            String optionB = q.getOptionB();
            String optionC = q.getOptionC();
            String optionD = q.getOptionD();

            String correctAnswer = q.getCorrectAnswer();
            String modelAnswer = q.getModelAnswer();

            String correctAnswerText = "";

            // Determine correct answer text
            if (type.equals("Multiple Choice")) {

                switch (correctAnswer) {
                    case "A":
                        correctAnswerText = optionA;
                        break;
                    case "B":
                        correctAnswerText = optionB;
                        break;
                    case "C":
                        correctAnswerText = optionC;
                        break;
                    case "D":
                        correctAnswerText = optionD;
                        break;
                    default:
                        throw new java.sql.SQLException(
                            "Invalid correct answer for question " + (i + 1)
                        );
                }

            } else if (type.equals("True / False")) {

                correctAnswerText = correctAnswer;

            } else if (type.equals("Short Answer")) {

                correctAnswerText = modelAnswer;
            }

            // Insert Question
            try (java.sql.PreparedStatement questionPst =
                    con.prepareStatement(questionSQL)) {

                questionPst.setInt(1, quizId);
                questionPst.setString(2, question);
                questionPst.setString(3, type);
                questionPst.setString(4, correctAnswerText);

                questionPst.executeUpdate();
            }

            // Get Question ID
            int questionId;

            try (java.sql.Statement stmt = con.createStatement();
                 java.sql.ResultSet rs =
                     stmt.executeQuery("SELECT last_insert_rowid()")) {

                if (!rs.next()) {
                    throw new java.sql.SQLException(
                        "Could not get Question ID."
                    );
                }

                questionId = rs.getInt(1);
            }

            // Insert MCQ options
            if (type.equals("Multiple Choice")) {

                String[] options = {
                    optionA, optionB, optionC, optionD
                };

                String[] letters = {"A", "B", "C", "D"};

                for (int j = 0; j < options.length; j++) {

                    try (java.sql.PreparedStatement optionPst =
                            con.prepareStatement(optionSQL)) {

                        optionPst.setInt(1, questionId);
                        optionPst.setString(2, options[j]);

                        optionPst.setInt(
                            3,
                            letters[j].equals(correctAnswer) ? 1 : 0
                        );

                        optionPst.executeUpdate();
                    }
                }

            } else if (type.equals("True / False")) {

                String[] options = {"True", "False"};

                for (String option : options) {

                    try (java.sql.PreparedStatement optionPst =
                            con.prepareStatement(optionSQL)) {

                        optionPst.setInt(1, questionId);
                        optionPst.setString(2, option);

                        optionPst.setInt(
                            3,
                            option.equals(correctAnswer) ? 1 : 0
                        );

                        optionPst.executeUpdate();
                    }
                }
            }
        }

        // Commit all changes
        con.commit();

        int savedQuestionsCount = quizQuestions.size();

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Quiz saved successfully!\n"
            + "Quiz ID: " + quizId
            + "\nQuiz Title: " + quizTitle
            + "\nNumber of Questions: " + savedQuestionsCount
        );

        // Clear form after successful save
        jTextField2.setText("");
        txtDuration.setText("");
        cmbCourse.setSelectedIndex(-1);

        model.setRowCount(0);
        quizQuestions.clear();

    } catch (java.sql.SQLException e) {

        // Rollback if an error occurs
        if (con != null) {
            try {
                con.rollback();
            } catch (java.sql.SQLException ex) {
                ex.printStackTrace();
            }
        }

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Error saving quiz: " + e.getMessage()
        );

        e.printStackTrace();

    } finally {

        // Restore AutoCommit
        if (con != null) {
            try {
                con.setAutoCommit(true);
            } catch (java.sql.SQLException e) {
                e.printStackTrace();
            }
        }
    }

    
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed


    String question = jTextArea1.getText().trim();

    Object selectedType = jComboBox1.getSelectedItem();

    String type = selectedType == null
            ? ""
            : selectedType.toString().replace("-", "").trim();

    String optionA = jTextField3.getText().trim();
    String optionB = jTextField6.getText().trim();
    String optionC = jTextField4.getText().trim();
    String optionD = jTextField5.getText().trim();

    String correctAnswer = "";
    String modelAnswer = "";

    if (question.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(
                this, "Please enter the question."
        );
        return;
    }

    // Multiple Choice
    if (type.equals("Multiple Choice")) {

        if (optionA.isEmpty() || optionB.isEmpty()
                || optionC.isEmpty() || optionD.isEmpty()) {

            javax.swing.JOptionPane.showMessageDialog(
                    this, "Please fill in all four options."
            );
            return;
        }

        if (jComboBox2.getSelectedItem() == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Please select the correct answer."
            );
            return;
        }

        correctAnswer = jComboBox2.getSelectedItem().toString();
    }

    // True / False
    else if (type.equals("True / False")) {

        if (jComboBox2.getSelectedItem() == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Please select the correct answer."
            );
            return;
        }

        correctAnswer = jComboBox2.getSelectedItem().toString();
    }

    // Short Answer
    else if (type.equals("Short Answer")) {

        modelAnswer = txtModelAnswer.getText().trim();

        if (modelAnswer.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Please enter the model answer."
            );
            return;
        }
    }

    else {
        javax.swing.JOptionPane.showMessageDialog(
                this, "Please select a valid question type."
        );
        return;
    }

    // Create Question using Factory Pattern
    String[] options = {
        optionA, optionB, optionC, optionD
    };

    Question newQuestion = QuestionFactory.createQuestion(
            type,
            question,
            options,
            correctAnswer,
            modelAnswer
    );
    
    if (newQuestion == null) {
    JOptionPane.showMessageDialog(
        this,
        "Failed to create question. Please check the question type."
    );
    return;
}

    // Store the complete question in the List
    quizQuestions.add(0, newQuestion);

    // Display only 3 columns in JTable
    javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel) jTable1.getModel();

    String displayedAnswer = type.equals("Short Answer")
            ? modelAnswer
            : correctAnswer;

    model.insertRow(0, new Object[]{
        newQuestion.getQuestionText(),
        newQuestion.getQuestionType(),
        displayedAnswer
    });

    // Clear question fields
    jTextArea1.setText("");

    jTextField3.setText("");
    jTextField6.setText("");
    jTextField4.setText("");
    jTextField5.setText("");

    txtModelAnswer.setText("");

    if (jComboBox2.getItemCount() > 0) {
        jComboBox2.setSelectedIndex(0);
    }

    javax.swing.JOptionPane.showMessageDialog(
            this, "Question added successfully!"
    );

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
          updateQuestionType();
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
       TeacherDashboard dashboard = new TeacherDashboard(teacherId);
dashboard.setLocationRelativeTo(null);
dashboard.setVisible(true);
this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbCourse;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JLabel lblModelAnswer;
    private javax.swing.JTextField txtDuration;
    private javax.swing.JTextField txtModelAnswer;
    // End of variables declaration//GEN-END:variables
}
