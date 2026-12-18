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


public class QuizCopy extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(QuizCopy.class.getName());

    private int teacherId;
    private int quizId;
    private boolean updatingQuestionList = false;
private int originalQuizId;

private QuizTemplate originalQuiz;
private QuizTemplate copiedQuiz;

private DefaultTableModel model;
private int selectedQuestion = -1;

private boolean loading = false;


public QuizCopy(int teacherId, int quizId) {

    initComponents();

    // Keep the positions of visible components fixed
    ((javax.swing.GroupLayout) jPanel2.getLayout())
            .setHonorsVisibility(false);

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

    // Original Quiz Selection
    cmbCourse2.addActionListener(evt -> {
        if (!loading) {
            loadSelectedQuiz();
        }
    });

    // Question Selection
    cmbCourse1.addActionListener(evt -> {

        if (updatingQuestionList || copiedQuiz == null) {
            return;
        }

        int index = cmbCourse1.getSelectedIndex();

        if (index >= 0) {
            showQuestionAt(index);
        }
    });

    // Table Selection
    jTable1.getSelectionModel().addListSelectionListener(evt -> {

        if (!evt.getValueIsAdjusting()) {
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
        if (con == null || con.isClosed()) {
    JOptionPane.showMessageDialog(
        this,
        "Database connection is not available.",
        "Database Error",
        JOptionPane.ERROR_MESSAGE
    );
    loading = false;
    return;
}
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

    if (cmbCourse2.getSelectedItem() == null) {
        return;
    }

    String selected = cmbCourse2.getSelectedItem().toString();

    try {

        // Get original Quiz ID
        originalQuizId = Integer.parseInt(
                selected.split(" - ")[0].trim()
        );

        String sql =
        "SELECT q.Title, q.Duration, q.Course_id " +
        "FROM Quizzes q " +
        "JOIN Courses c ON q.Course_id = c.Course_id " +
        "WHERE q.Quiz_id = ? AND c.Teacher_id = ?";

        Connection con = DatabaseConnection.getInstance().getConnection();
        if (con == null || con.isClosed()) {
    throw new SQLException("Database connection is not available.");
}

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, originalQuizId);
            ps.setInt(2, teacherId);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Quiz not found."
                    );

                    copiedQuiz = null;
                    originalQuiz = null;

                    showQuestions();
                    clearFields();

                    return;
                }

                String title = rs.getString("Title");
                int duration = rs.getInt("Duration");
                int courseId = rs.getInt("Course_id");

                // Load original questions
                List<QuizQuestion> questions =
                        loadQuestions(originalQuizId);

                if (questions == null) {
                    throw new SQLException("Could not load quiz questions.");
                }

                // Create original prototype
                originalQuiz = new QuizTemplate(
                        title,
                        "",
                        courseId,
                        duration,
                        questions
                );

                // Clone prototype to create independent copy
                // Create an independent copy using Prototype Pattern
                copiedQuiz = originalQuiz.clone();

                if (copiedQuiz == null) {
                    throw new SQLException("Could not create quiz copy.");
                }

                // Fill quiz information
                jTextField7.setText(title + " Copy");
                txtDuration.setText(String.valueOf(duration));

                // Clear old question fields and display copied questions
                clearFields();
                showQuestions();
            }
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "Invalid quiz selection."
        );

    } catch (Exception e) {

        copiedQuiz = null;
        originalQuiz = null;

        showQuestions();
        clearFields();

        JOptionPane.showMessageDialog(
                this,
                "Error loading quiz: " + e.getMessage()
        );
    }
}

private List<QuizQuestion> loadQuestions(int quizId)
        throws SQLException {

    List<QuizQuestion> questions = new ArrayList<>();

    String sql =
        "SELECT Question_id, Question_text, Question_type, Correct_answer " +
        "FROM Questions WHERE Quiz_id = ?";

    Connection con = DatabaseConnection.getInstance().getConnection();
    if (con == null || con.isClosed()) {
    throw new SQLException("Database connection is not available.");
}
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
    "SELECT Option_text FROM Options " +
    "WHERE Question_id = ? ORDER BY Option_id";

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

    updatingQuestionList = true;

    model.setRowCount(0);
    cmbCourse1.removeAllItems();

    if (copiedQuiz != null) {

        List<QuizQuestion> questions = copiedQuiz.getQuestions();

        for (QuizQuestion q : questions) {

            cmbCourse1.addItem(q.getQuestionText());

            String answer = q.getCorrectAnswer();

            if (q.getQuestionType().equals("Multiple Choice")) {
                answer = q.getCorrectAnswer();
            } else if (q.getQuestionType().equals("Short Answer")) {
                answer = q.getModelAnswer();
            }

            model.addRow(new Object[]{
                q.getQuestionText(),
                q.getQuestionType(),
                answer
            });
        }
    }

    cmbCourse1.setSelectedIndex(-1);
    selectedQuestion = -1;

    updatingQuestionList = false;
}

private void showQuestionAt(int index) {

    if (copiedQuiz == null) return;

    List<QuizQuestion> questions = copiedQuiz.getQuestions();

    if (index < 0 || index >= questions.size()) return;

    selectedQuestion = index;

    QuizQuestion q = questions.get(index);

    ModifiedorNewQuestion.setText(q.getQuestionText());

    jComboBox1.setSelectedItem("- " + q.getQuestionType());

    changeQuestionType();

    optionA.setText(q.getOptionA());
    optionB.setText(q.getOptionB());
    optionC.setText(q.getOptionC());
    optionD.setText(q.getOptionD());;

    jComboBox2.setSelectedItem(q.getCorrectAnswer());

    txtModelAnswer.setText(q.getModelAnswer());

    updatingQuestionList = true;
    cmbCourse1.setSelectedIndex(index);
    updatingQuestionList = false;

    jTable1.setRowSelectionInterval(index, index);
}


private void changeQuestionType() {

    if (jComboBox1.getSelectedItem() == null) {
        return;
    }

    String type = jComboBox1.getSelectedItem().toString()
            .replace("-", "").trim();

    boolean mcq = type.equals("Multiple Choice");
    boolean tf = type.equals("True / False");
    boolean shortAnswer = type.equals("Short Answer");

    // Option A
    jLabel6.setVisible(mcq);
    optionA.setVisible(mcq);

    // Option B
    jLabel7.setVisible(mcq);
    optionB.setVisible(mcq);

    // Option C
    jLabel9.setVisible(mcq);
    optionC.setVisible(mcq);

    // Option D
    jLabel10.setVisible(mcq);
    optionD.setVisible(mcq);

    // Correct Answer
    jLabel12.setVisible(mcq || tf);
    jComboBox2.setVisible(mcq || tf);

    // Model Answer
    lblModelAnswer.setVisible(shortAnswer);
    txtModelAnswer.setVisible(shortAnswer);

    // Correct Answer choices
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

    jPanel2.revalidate();
    jPanel2.repaint();
}


private void showSelectedQuestion() {

    int row = jTable1.getSelectedRow();

    if (row == -1 || copiedQuiz == null) return;

    int modelRow = jTable1.convertRowIndexToModel(row);

    showQuestionAt(modelRow);
}

private QuizQuestion getQuestionFromForm() {

    if (jComboBox1.getSelectedItem() == null) {
        throw new IllegalArgumentException("Select question type");
    }

    String text = ModifiedorNewQuestion.getText().trim();

    if (text.isEmpty()) {
        throw new IllegalArgumentException("Enter question text");
    }

    String type = jComboBox1.getSelectedItem().toString()
            .replace("- ", "").trim();

    String a = optionA.getText().trim();
    String b = optionB.getText().trim();
    String c = optionC.getText().trim();
    String d = optionD.getText().trim(); 

    String correct = jComboBox2.getSelectedItem() == null
            ? "" : jComboBox2.getSelectedItem().toString();

    String answer = txtModelAnswer.getText().trim();

    String[] options = {a, b, c, d};

    if (type.equals("Multiple Choice")) {

        if (a.isEmpty() || b.isEmpty() || c.isEmpty() || d.isEmpty()) {
            throw new IllegalArgumentException("Enter all four options");
        }

        if (correct.isEmpty()) {
            throw new IllegalArgumentException("Select correct answer");
        }

    } else if (type.equals("True / False")) {

        if (!correct.equals("True") && !correct.equals("False")) {
            throw new IllegalArgumentException("Select True or False");
        }

    } else if (type.equals("Short Answer")) {

        if (answer.isEmpty()) {
            throw new IllegalArgumentException("Enter model answer");
        }
    }

    Question q = QuestionFactory.createQuestion(
            type, text, options, correct, answer
    );
    
    if (q == null) {
    throw new IllegalArgumentException(
        "Failed to create question. Invalid question type."
    );
}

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
        optionA = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        optionD = new javax.swing.JTextField();
        optionC = new javax.swing.JTextField();
        optionB = new javax.swing.JTextField();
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
        Question = new javax.swing.JLabel();
        ModifiedorNewQuestion = new javax.swing.JTextField();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();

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
        jLabel5.setText("Questions :");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setText("Option A");

        optionA.addActionListener(this::optionAActionPerformed);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setText("Option B");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setText("Option C");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setText("Option D");

        optionD.addActionListener(this::optionDActionPerformed);

        jButton1.setBackground(new java.awt.Color(102, 0, 102));
        jButton1.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Update Question");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jPanel3.setBackground(new java.awt.Color(66, 0, 99));

        jLabel8.setFont(new java.awt.Font("Showcard Gothic", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Edit Question");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 210, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 6, Short.MAX_VALUE)
                .addComponent(jLabel8))
        );

        jSeparator3.setBackground(new java.awt.Color(153, 0, 153));
        jSeparator3.setForeground(new java.awt.Color(153, 0, 153));

        jPanel4.setBackground(new java.awt.Color(66, 0, 99));
        jPanel4.setForeground(new java.awt.Color(255, 255, 255));

        jLabel11.setBackground(new java.awt.Color(204, 0, 153));
        jLabel11.setFont(new java.awt.Font("Showcard Gothic", 1, 24)); // NOI18N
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

        Question.setBackground(new java.awt.Color(102, 0, 153));
        Question.setFont(new java.awt.Font("Segoe UI", 3, 18)); // NOI18N
        Question.setText("Question:");

        jButton6.setBackground(new java.awt.Color(102, 0, 102));
        jButton6.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Add Question");
        jButton6.addActionListener(this::jButton6ActionPerformed);

        jButton7.setBackground(new java.awt.Color(102, 0, 102));
        jButton7.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Delete Quiz");
        jButton7.addActionListener(this::jButton7ActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 539, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(47, 47, 47)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)))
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
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbCourse1, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(106, 106, 106)
                                .addComponent(optionA, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(Question, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addGap(32, 32, 32)
                                .addComponent(optionC, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(lblModelAnswer)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtModelAnswer, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel6))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(98, 98, 98)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(optionB, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(optionD, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(ModifiedorNewQuestion, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(49, 49, 49)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel12)
                                        .addGap(18, 18, 18))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(4, 4, 4)))
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(49, 49, 49)
                                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(42, 42, 42)
                                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1225, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 1239, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 1239, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbCourse1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ModifiedorNewQuestion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Question, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(27, 27, 27)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(optionA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel6))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel7)
                        .addComponent(optionB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel12)
                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(optionC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(optionD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(33, 33, 33)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtModelAnswer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblModelAnswer)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(52, 52, 52)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15))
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

    updatingQuestionList = true;

    cmbCourse1.setSelectedIndex(-1);

    updatingQuestionList = false;

    ModifiedorNewQuestion.setText("");

    optionA.setText("");
    optionB.setText("");
    optionD.setText("");
    optionC.setText("");

    txtModelAnswer.setText("");

    selectedQuestion = -1;

    jTable1.clearSelection();

    jComboBox1.setSelectedIndex(0);
    changeQuestionType();

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        if (copiedQuiz == null) {
        JOptionPane.showMessageDialog(this, "Select a quiz first");
        return;
    }

    String title = jTextField7.getText().trim();

    int duration;

    try {
        duration = Integer.parseInt(txtDuration.getText().trim());
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Invalid duration");
        return;
    }

    if (title.isEmpty() || duration <= 0) {
        JOptionPane.showMessageDialog(this, "Enter valid quiz information");
        return;
    }

    Connection con = null;
    boolean oldAutoCommit = true;

    try {
        con = DatabaseConnection.getInstance().getConnection();
        if (con == null || con.isClosed()) {
    throw new SQLException("Database connection is not available.");
}
        
        oldAutoCommit = con.getAutoCommit();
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
            if (con != null) {
    con.setAutoCommit(oldAutoCommit);
}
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
   if (copiedQuiz == null || selectedQuestion < 0) {
        JOptionPane.showMessageDialog(this, "Select a question first");
        return;
    }

    try {

        QuizQuestion updatedQuestion = getQuestionFromForm();

        copiedQuiz.updateQuestion(selectedQuestion, updatedQuestion);

        showQuestions();
        clearFields();

        JOptionPane.showMessageDialog(this,
                "Question updated successfully!");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void optionDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optionDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_optionDActionPerformed

    private void optionAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optionAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_optionAActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
           changeQuestionType();
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jTextField7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField7ActionPerformed

    private void jTextField8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField8ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
         if (copiedQuiz == null || selectedQuestion < 0) {
        JOptionPane.showMessageDialog(this, "Select a question first");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this question?",
            "Delete Question",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {

        copiedQuiz.removeQuestion(selectedQuestion);

        showQuestions();
        clearFields();

        JOptionPane.showMessageDialog(this,
                "Question deleted successfully!");
    }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        dispose();

    new TeacherDashboard(teacherId).setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        if (copiedQuiz == null) {
        JOptionPane.showMessageDialog(this, "Select an original quiz first");
        return;
    }

    try {

        QuizQuestion newQuestion = getQuestionFromForm();

        copiedQuiz.addQuestion(newQuestion);

        showQuestions();
        clearFields();

        JOptionPane.showMessageDialog(this,
                "Question added successfully!");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
         if (cmbCourse2.getSelectedItem() == null) {
        JOptionPane.showMessageDialog(
                this,
                "Please select a quiz first."
        );
        return;
    }

    int quizIdToDelete;

    try {
        String selected = cmbCourse2.getSelectedItem().toString();
        quizIdToDelete = Integer.parseInt(
                selected.split(" - ")[0].trim()
        );
    } catch (Exception e) {
        JOptionPane.showMessageDialog(
                this,
                "Invalid quiz selection."
        );
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to permanently delete this quiz?\n\n"
            + "All questions, options, student answers and results "
            + "belonging to this quiz will also be deleted.",
            "Delete Quiz",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    if (confirm != JOptionPane.YES_OPTION) {
        return;
    }

    Connection con = null;
    boolean oldAutoCommit = true;

    try {

        con = DatabaseConnection.getInstance().getConnection();
        
        if (con == null || con.isClosed()) {
    throw new SQLException("Database connection is not available.");
}

        oldAutoCommit = con.getAutoCommit();
        con.setAutoCommit(false);

        // 1. Verify that this quiz belongs to the logged-in teacher
        String checkSQL =
                "SELECT q.Quiz_id "
                + "FROM Quizzes q "
                + "JOIN Courses c ON q.Course_id = c.Course_id "
                + "WHERE q.Quiz_id = ? AND c.Teacher_id = ?";

        try (PreparedStatement ps = con.prepareStatement(checkSQL)) {

            ps.setInt(1, quizIdToDelete);
            ps.setInt(2, teacherId);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    throw new SQLException(
                            "You are not allowed to delete this quiz."
                    );
                }
            }
        }

        // 2. Delete student answers
        String deleteAnswers =
                "DELETE FROM StudentAnswers "
                + "WHERE Result_id IN ("
                + "SELECT Result_id FROM Results WHERE Quiz_id = ?"
                + ")";

        try (PreparedStatement ps = con.prepareStatement(deleteAnswers)) {
            ps.setInt(1, quizIdToDelete);
            ps.executeUpdate();
        }

        // 3. Delete student results
        String deleteResults =
                "DELETE FROM Results WHERE Quiz_id = ?";

        try (PreparedStatement ps = con.prepareStatement(deleteResults)) {
            ps.setInt(1, quizIdToDelete);
            ps.executeUpdate();
        }

        // 4. Delete question options
        String deleteOptions =
                "DELETE FROM Options "
                + "WHERE Question_id IN ("
                + "SELECT Question_id FROM Questions WHERE Quiz_id = ?"
                + ")";

        try (PreparedStatement ps = con.prepareStatement(deleteOptions)) {
            ps.setInt(1, quizIdToDelete);
            ps.executeUpdate();
        }

        // 5. Delete questions
        String deleteQuestions =
                "DELETE FROM Questions WHERE Quiz_id = ?";

        try (PreparedStatement ps = con.prepareStatement(deleteQuestions)) {
            ps.setInt(1, quizIdToDelete);
            ps.executeUpdate();
        }

        // 6. Delete the quiz
        String deleteQuiz =
                "DELETE FROM Quizzes WHERE Quiz_id = ?";

        try (PreparedStatement ps = con.prepareStatement(deleteQuiz)) {
            ps.setInt(1, quizIdToDelete);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Quiz was not found.");
            }
        }

        // Save all deletions together
        con.commit();

        // Reset current quiz data
        originalQuizId = -1;
        copiedQuiz = null;
        originalQuiz = null;

        // Refresh quiz list
        loadQuizzes();

        cmbCourse2.setSelectedIndex(-1);

        // Clear question list
        model.setRowCount(0);
        cmbCourse1.removeAllItems();

        // Clear quiz information
        jTextField7.setText("");
        txtDuration.setText("");
        jTextField8.setText("");

        // Clear question fields
        clearFields();

        JOptionPane.showMessageDialog(
                this,
                "Quiz and all its related data deleted successfully!"
        );

    } catch (SQLException e) {

        if (con != null) {
            try {
                con.rollback();
            } catch (SQLException rollbackError) {
                rollbackError.printStackTrace();
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Error deleting quiz:\n" + e.getMessage(),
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
    }//GEN-LAST:event_jButton7ActionPerformed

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
    private javax.swing.JTextField ModifiedorNewQuestion;
    private javax.swing.JLabel Question;
    private javax.swing.JComboBox<String> cmbCourse1;
    private javax.swing.JComboBox<String> cmbCourse2;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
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
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JLabel lblModelAnswer;
    private javax.swing.JTextField optionA;
    private javax.swing.JTextField optionB;
    private javax.swing.JTextField optionC;
    private javax.swing.JTextField optionD;
    private javax.swing.JTextField txtDuration;
    private javax.swing.JTextField txtModelAnswer;
    // End of variables declaration//GEN-END:variables
}
