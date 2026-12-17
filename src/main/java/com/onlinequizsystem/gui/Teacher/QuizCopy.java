package com.onlinequizsystem.gui.Teacher;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import com.onlinequizsystem.database.DatabaseConnection;
import com.onlinequizsystem.Factory.Question;
import com.onlinequizsystem.Factory.QuestionFactory;
import com.onlinequizsystem.Prototype.QuizQuestion;
import com.onlinequizsystem.Prototype.QuizTemplate;
import com.onlinequizsystem.Prototype.QuizManager;

public class QuizCopy extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(QuizCopy.class.getName());

    private int teacherId;
    private int quizId;
private int originalQuizId;

private QuizTemplate originalQuiz;
private QuizTemplate copiedQuiz;

private DefaultTableModel model;
private int selectedQuestion = -1;

private boolean loading = false;

public QuizCopy(int teacherId, int quizId) {

    initComponents();

    this.teacherId = teacherId;
    this.originalQuizId = quizId;

    setLocationRelativeTo(null);
    setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

    model = new DefaultTableModel(
        new String[]{"Question", "Type", "Correct Answer"}, 0
    ) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    jTable1.setModel(model);

    loadQuizzes();

    jComboBox1.addActionListener(e -> changeQuestionType());

    cmbCourse2.addActionListener(e -> {
        if (!loading) {
            loadSelectedQuiz();
        }
    });

    jTable1.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {
            showSelectedQuestion();
        }
    });

    String selectedQuiz = findQuizItem(quizId);

    if (selectedQuiz != null) {
        cmbCourse2.setSelectedItem(selectedQuiz);
    }
}

public QuizCopy() {
    this(0, 0);
}


private void loadQuizzes() {

    loading = true;
    cmbCourse2.removeAllItems();

    String sql =
        "SELECT q.Quiz_id, q.Title " +
        "FROM Quizzes q " +
        "JOIN Courses c ON q.Course_id = c.Course_id " +
        "WHERE c.Teacher_id = ?";

    try {
        Connection con = DatabaseConnection.getInstance().getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, teacherId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            cmbCourse2.addItem(
                rs.getInt("Quiz_id") + " - " + rs.getString("Title")
            );
        }

        rs.close();
        ps.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }

    loading = false;
}

private String findQuizItem(int quizId) {

    if (quizId <= 0) {
        return null;
    }

    for (int i = 0; i < cmbCourse2.getItemCount(); i++) {

        String item = cmbCourse2.getItemAt(i);

        if (item.startsWith(quizId + " - ")) {
            return item;
        }
    }

    return null;
}

private void loadSelectedQuiz() {

    if (cmbCourse2.getSelectedItem() == null) return;

    String selected = cmbCourse2.getSelectedItem().toString();

    originalQuizId = Integer.parseInt(selected.split(" - ")[0]);

    String sql =
        "SELECT Title, Duration, Course_id " +
        "FROM Quizzes WHERE Quiz_id = ?";

    try {
        Connection con = DatabaseConnection.getInstance().getConnection();

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, originalQuizId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            String title = rs.getString("Title");
            int duration = rs.getInt("Duration");
            int courseId = rs.getInt("Course_id");

            List<QuizQuestion> questions =
                loadQuestions(originalQuizId);

            originalQuiz = new QuizTemplate(
                title, "", courseId, duration, questions
            );

            QuizManager manager = new QuizManager(originalQuiz);

            copiedQuiz = manager.createQuiz();

            jTextField7.setText(title + " Copy");
            txtDuration.setText(String.valueOf(duration));

            showQuestions();
        }

        rs.close();
        ps.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}

private List<QuizQuestion> loadQuestions(int quizId)
        throws SQLException {

    List<QuizQuestion> questions = new ArrayList<>();

    String sql =
        "SELECT Question_id, Question_text, Question_type, Correct_answer " +
        "FROM Questions WHERE Quiz_id = ?";

    Connection con = DatabaseConnection.getInstance().getConnection();

    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, quizId);

    ResultSet rs = ps.executeQuery();

    while (rs.next()) {

        int questionId = rs.getInt("Question_id");

        String text = rs.getString("Question_text");
        String type = rs.getString("Question_type");
        String answer = rs.getString("Correct_answer");

        String a = "";
        String b = "";
        String c = "";
        String d = "";
        String correct = "";
        String modelAnswer = "";

        if (type.equals("Multiple Choice")) {

            String optionSQL =
                "SELECT Option_text FROM Options WHERE Question_id = ?";

            PreparedStatement optionPS = con.prepareStatement(optionSQL);
            optionPS.setInt(1, questionId);

            ResultSet optionRS = optionPS.executeQuery();

            String[] options = new String[4];
            int i = 0;

            while (optionRS.next() && i < 4) {
                options[i++] = optionRS.getString("Option_text");
            }

            optionRS.close();
            optionPS.close();

            a = options[0] == null ? "" : options[0];
            b = options[1] == null ? "" : options[1];
            c = options[2] == null ? "" : options[2];
            d = options[3] == null ? "" : options[3];

            if (answer.equals(a)) correct = "A";
            else if (answer.equals(b)) correct = "B";
            else if (answer.equals(c)) correct = "C";
            else if (answer.equals(d)) correct = "D";

        } else if (type.equals("True / False")) {

            correct = answer;

        } else {

            modelAnswer = answer;
        }

        questions.add(new QuizQuestion(
            text, type, a, b, c, d, correct, modelAnswer
        ));
    }

    rs.close();
    ps.close();

    return questions;
}

private void showQuestions() {

    model.setRowCount(0);

    if (copiedQuiz == null) return;

    for (QuizQuestion q : copiedQuiz.getQuestions()) {

        model.addRow(new Object[]{
            q.getQuestionText(),
            q.getQuestionType(),
            q.getCorrectAnswer()
        });
    }
}

private void changeQuestionType() {

    String type = jComboBox1.getSelectedItem().toString();

    boolean mcq = type.contains("Multiple Choice");
    boolean tf = type.contains("True / False");

    jLabel6.setVisible(mcq);
    jLabel7.setVisible(mcq);
    jLabel9.setVisible(mcq);
    jLabel10.setVisible(mcq);

    jTextField3.setVisible(mcq);
    jTextField6.setVisible(mcq);
    jTextField4.setVisible(mcq);
    jTextField5.setVisible(mcq);

    jLabel12.setVisible(mcq || tf);
    jComboBox2.setVisible(mcq || tf);

    lblModelAnswer.setVisible(!mcq && !tf);
    txtModelAnswer.setVisible(!mcq && !tf);

    jComboBox2.removeAllItems();

    if (mcq) {
        jComboBox2.addItem("A");
        jComboBox2.addItem("B");
        jComboBox2.addItem("C");
        jComboBox2.addItem("D");
    } else if (tf) {
        jComboBox2.addItem("True");
        jComboBox2.addItem("False");
    }
}

private void showSelectedQuestion() {

    int row = jTable1.getSelectedRow();

    if (row == -1 || copiedQuiz == null) return;

    selectedQuestion = jTable1.convertRowIndexToModel(row);

    QuizQuestion q = copiedQuiz.getQuestions().get(selectedQuestion);

    cmbCourse1.setSelectedItem(q.getQuestionText());

    jComboBox1.setSelectedItem("- " + q.getQuestionType());

    changeQuestionType();

    jTextField3.setText(q.getOptionA());
    jTextField6.setText(q.getOptionB());
    jTextField4.setText(q.getOptionC());
    jTextField5.setText(q.getOptionD());

    jComboBox2.setSelectedItem(q.getCorrectAnswer());

    txtModelAnswer.setText(q.getModelAnswer());
}

private QuizQuestion getQuestionFromForm() {

    if (cmbCourse1.getSelectedItem() == null ||
        jComboBox1.getSelectedItem() == null) {
        throw new IllegalArgumentException("Enter question and type");
    }

    String text = cmbCourse1.getSelectedItem().toString().trim();

    String type = jComboBox1.getSelectedItem().toString()
            .replace("- ", "").trim();

    String a = jTextField3.getText().trim();
    String b = jTextField6.getText().trim();
    String c = jTextField4.getText().trim();
    String d = jTextField5.getText().trim();

    String correct = jComboBox2.getSelectedItem() == null
            ? "" : jComboBox2.getSelectedItem().toString();

    String answer = txtModelAnswer.getText().trim();

    String[] options = {a, b, c, d};

    Question q = QuestionFactory.createQuestion(
            type, text, options, correct, answer
    );

    return new QuizQuestion(
            q.getQuestionText(),
            q.getQuestionType(),
            q.getOptionA(),
            q.getOptionB(),
            q.getOptionC(),
            q.getOptionD(),
            q.getCorrectAnswer(),
            q.getModelAnswer()
    );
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
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel5 = new javax.swing.JLabel();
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
        jLabel13 = new javax.swing.JLabel();
        txtDuration = new javax.swing.JTextField();
        lblModelAnswer = new javax.swing.JLabel();
        txtModelAnswer = new javax.swing.JTextField();
        cmbCourse1 = new javax.swing.JComboBox<>();
        cmbCourse2 = new javax.swing.JComboBox<>();
        jTextField7 = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jTextField8 = new javax.swing.JTextField();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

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
        jLabel1.setText("Edit Quiz");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 20, 130, 40));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Duration (Minutes) :");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Quiz Title :");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "- Multiple Choice", "- True / False", "- Short Answer" }));
        jComboBox1.addActionListener(this::jComboBox1ActionPerformed);

        jLabel4.setBackground(new java.awt.Color(102, 0, 153));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel4.setText("Question Type :");

        jSeparator2.setBackground(new java.awt.Color(204, 0, 204));
        jSeparator2.setForeground(new java.awt.Color(204, 0, 204));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        jLabel5.setText("Question :");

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
        jButton1.setText("Update Question");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jPanel3.setBackground(new java.awt.Color(66, 0, 99));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Edit Question");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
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
        jButton2.setText("Save Copy");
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

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setText("Original Quiz :");

        lblModelAnswer.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblModelAnswer.setText("Model Answer :");

        cmbCourse1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cmbCourse2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jTextField7.addActionListener(this::jTextField7ActionPerformed);

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel14.setText("Subject :");

        jTextField8.addActionListener(this::jTextField8ActionPerformed);

        jButton4.setBackground(new java.awt.Color(102, 0, 102));
        jButton4.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Delete Question");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jButton5.setBackground(new java.awt.Color(102, 0, 102));
        jButton5.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Back To Dashboard");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(67, 67, 67)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 605, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, 173, Short.MAX_VALUE)
                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, 173, Short.MAX_VALUE)))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(109, 109, 109)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cmbCourse2, 0, 277, Short.MAX_VALUE)
                    .addComponent(jTextField7))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel2))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtDuration, javax.swing.GroupLayout.DEFAULT_SIZE, 231, Short.MAX_VALUE)
                    .addComponent(jTextField8)))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbCourse1, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE))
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
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(98, 98, 98)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(49, 49, 49))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addGap(18, 18, 18)
                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1225, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 1239, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 1239, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(cmbCourse2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14)
                    .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbCourse1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(27, 27, 27)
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
                    .addComponent(lblModelAnswer)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(0, 0, 0))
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
       clearFields();
}

private void clearFields() {

    cmbCourse1.setSelectedItem("");

    jTextField3.setText("");
    jTextField6.setText("");
    jTextField4.setText("");
    jTextField5.setText("");

    txtModelAnswer.setText("");

    selectedQuestion = -1;

    jTable1.clearSelection();

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (copiedQuiz == null) {
        JOptionPane.showMessageDialog(this, "Select a quiz first");
        return;
    }

    String title = jTextField7.getText().trim();

    int duration;

    try {
        duration = Integer.parseInt(txtDuration.getText());
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Invalid duration");
        return;
    }

    if (title.isEmpty() || duration <= 0) {
        JOptionPane.showMessageDialog(this, "Enter valid quiz information");
        return;
    }

    Connection con = null;

    try {
        con = DatabaseConnection.getInstance().getConnection();

        con.setAutoCommit(false);

        String sql =
            "INSERT INTO Quizzes (Title, Duration, Course_id, Status) " +
            "VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, title);
        ps.setInt(2, duration);
        ps.setInt(3, copiedQuiz.getCourseId());
        ps.setString(4, "Active");

        ps.executeUpdate();
        ps.close();

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery("SELECT last_insert_rowid()");

        rs.next();

        int newQuizId = rs.getInt(1);

        rs.close();
        st.close();

        for (QuizQuestion q : copiedQuiz.getQuestions()) {

            String type = q.getQuestionType();

            String answer;

            if (type.equals("Multiple Choice")) {

                switch (q.getCorrectAnswer()) {
                    case "A": answer = q.getOptionA(); break;
                    case "B": answer = q.getOptionB(); break;
                    case "C": answer = q.getOptionC(); break;
                    case "D": answer = q.getOptionD(); break;
                    default: throw new Exception("Invalid correct answer");
                }

            } else if (type.equals("True / False")) {

                answer = q.getCorrectAnswer();

            } else {

                answer = q.getModelAnswer();
            }

            String questionSQL =
                "INSERT INTO Questions " +
                "(Quiz_id, Question_text, Question_type, Correct_answer) " +
                "VALUES (?, ?, ?, ?)";

            PreparedStatement qps = con.prepareStatement(questionSQL);

            qps.setInt(1, newQuizId);
            qps.setString(2, q.getQuestionText());
            qps.setString(3, type);
            qps.setString(4, answer);

            qps.executeUpdate();
            qps.close();

            ResultSet idRS = con.createStatement()
                    .executeQuery("SELECT last_insert_rowid()");

            idRS.next();

            int questionId = idRS.getInt(1);

            idRS.close();

            if (type.equals("Multiple Choice")) {

                insertOption(con, questionId, q.getOptionA(),
                        q.getCorrectAnswer().equals("A"));

                insertOption(con, questionId, q.getOptionB(),
                        q.getCorrectAnswer().equals("B"));

                insertOption(con, questionId, q.getOptionC(),
                        q.getCorrectAnswer().equals("C"));

                insertOption(con, questionId, q.getOptionD(),
                        q.getCorrectAnswer().equals("D"));

            } else if (type.equals("True / False")) {

                insertOption(con, questionId, "True",
                        q.getCorrectAnswer().equals("True"));

                insertOption(con, questionId, "False",
                        q.getCorrectAnswer().equals("False"));
            }
        }

        con.commit();

        JOptionPane.showMessageDialog(this, "Quiz copied successfully!");

        model.setRowCount(0);
        copiedQuiz = null;
        originalQuiz = null;

        jTextField7.setText("");
        txtDuration.setText("");

        loadQuizzes();

    } catch (Exception e) {

        try {
            if (con != null) con.rollback();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        JOptionPane.showMessageDialog(this, e.getMessage());

    } finally {
        try {
            if (con != null) con.setAutoCommit(true);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }  
    }    
    
    private void insertOption(Connection con, int questionId,
                          String option, boolean correct)
        throws SQLException {

    String sql =
        "INSERT INTO Options (Question_id, Option_text, Is_correct) " +
        "VALUES (?, ?, ?)";

    PreparedStatement ps = con.prepareStatement(sql);

    ps.setInt(1, questionId);
    ps.setString(2, option);
    ps.setInt(3, correct ? 1 : 0);

    ps.executeUpdate();
    ps.close();

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
   if (copiedQuiz == null || selectedQuestion == -1) {
        JOptionPane.showMessageDialog(this, "Select a question first");
        return;
    }

    try {
        QuizQuestion q = getQuestionFromForm();

        copiedQuiz.updateQuestion(selectedQuestion, q);

        showQuestions();
        clearFields();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    
    
    
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed

    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jTextField7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField7ActionPerformed

    private void jTextField8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField8ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        if (copiedQuiz == null || selectedQuestion == -1) {
        JOptionPane.showMessageDialog(this, "Select a question first");
        return;
    }

    copiedQuiz.removeQuestion(selectedQuestion);

    showQuestions();
    clearFields();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        dispose();

    new TeacherDashboard(teacherId).setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new QuizCopy().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbCourse1;
    private javax.swing.JComboBox<String> cmbCourse2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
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
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JLabel lblModelAnswer;
    private javax.swing.JTextField txtDuration;
    private javax.swing.JTextField txtModelAnswer;
    // End of variables declaration//GEN-END:variables
}
