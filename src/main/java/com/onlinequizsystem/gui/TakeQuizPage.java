 package com.onlinequizsystem.gui;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class TakeQuizPage extends javax.swing.JPanel {

    public TakeQuizPage() {
        initComponents();
        initPage();
        applyColors();
    }

    public TakeQuizPage(Student student) {
        initComponents();
        initPage();
        applyColors();
        this.student = student;
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        listPanel = new javax.swing.JPanel();
        listTitleLabel = new javax.swing.JLabel();
        listSubtitleLabel = new javax.swing.JLabel();
        quizListHost = new javax.swing.JPanel();
        solvePanel = new javax.swing.JPanel();
        quizTitleLabel = new javax.swing.JLabel();
        timeCaptionLabel = new javax.swing.JLabel();
        timerLabel = new javax.swing.JLabel();
        progressHost = new javax.swing.JPanel();
        counterLabel = new javax.swing.JLabel();
        questionCard = new javax.swing.JPanel();
        badgeHost = new javax.swing.JPanel();
        questionLabel = new javax.swing.JLabel();
        answerHost = new javax.swing.JPanel();
        previousButton = new javax.swing.JButton();
        nextButton = new javax.swing.JButton();
        submitButton = new javax.swing.JButton();

        setBackground(new java.awt.Color(244, 246, 251));
        setLayout(null);

        listPanel.setLayout(null);
        listPanel.setOpaque(false);
        solvePanel.setLayout(null);
        solvePanel.setOpaque(false);
        solvePanel.setVisible(false);
        this.add(listPanel);
        listPanel.setBounds(0, 0, 880, 630);

        listTitleLabel.setFont(new java.awt.Font("Dialog", 1, 24));
        listTitleLabel.setForeground(new java.awt.Color(27, 35, 51));
        listTitleLabel.setText("Take Quiz");
        listSubtitleLabel.setFont(new java.awt.Font("Dialog", 0, 14));
        listSubtitleLabel.setForeground(new java.awt.Color(107, 116, 136));
        listSubtitleLabel.setText("Choose a quiz and start your attempt.");
        quizListHost.setLayout(null);
        quizListHost.setOpaque(false);
        listPanel.add(listTitleLabel);
        listTitleLabel.setBounds(30, 26, 300, 34);
        listPanel.add(listSubtitleLabel);
        listSubtitleLabel.setBounds(30, 66, 520, 20);
        listPanel.add(quizListHost);
        quizListHost.setBounds(30, 104, 820, 486);



        this.add(solvePanel);
        solvePanel.setBounds(0, 0, 880, 630);

        quizTitleLabel.setFont(new java.awt.Font("Dialog", 1, 18));
        quizTitleLabel.setForeground(new java.awt.Color(27, 35, 51));
        quizTitleLabel.setText("");
        timeCaptionLabel.setFont(new java.awt.Font("Dialog", 0, 12));
        timeCaptionLabel.setForeground(new java.awt.Color(107, 116, 136));
        timeCaptionLabel.setText("Time left");
        timerLabel.setFont(new java.awt.Font("Dialog", 1, 14));
        timerLabel.setForeground(new java.awt.Color(217, 142, 11));
        timerLabel.setText("00:00");
        progressHost.setLayout(null);
        progressHost.setOpaque(false);
        counterLabel.setFont(new java.awt.Font("Dialog", 0, 14));
        counterLabel.setForeground(new java.awt.Color(107, 116, 136));
        counterLabel.setText("");
        questionCard.setLayout(null);
        questionCard.setBackground(new java.awt.Color(255, 255, 255));
        previousButton.setBackground(new java.awt.Color(237, 240, 246));
        previousButton.setBorderPainted(false);
        previousButton.setFocusPainted(false);
        previousButton.setFont(new java.awt.Font("Dialog", 1, 14));
        previousButton.setForeground(new java.awt.Color(27, 35, 51));
        previousButton.setText("Back");
        nextButton.setBackground(new java.awt.Color(244, 230, 244));
        nextButton.setBorderPainted(false);
        nextButton.setFocusPainted(false);
        nextButton.setFont(new java.awt.Font("Dialog", 1, 14));
        nextButton.setForeground(new java.awt.Color(156, 30, 156));
        nextButton.setText("Next");
        submitButton.setBackground(new java.awt.Color(156, 30, 156));
        submitButton.setBorderPainted(false);
        submitButton.setFocusPainted(false);
        submitButton.setFont(new java.awt.Font("Dialog", 1, 14));
        submitButton.setForeground(new java.awt.Color(255, 255, 255));
        submitButton.setText("Submit Quiz");
        solvePanel.add(quizTitleLabel);
        quizTitleLabel.setBounds(30, 24, 420, 26);
        solvePanel.add(timeCaptionLabel);
        timeCaptionLabel.setBounds(698, 30, 62, 18);
        solvePanel.add(timerLabel);
        timerLabel.setBounds(766, 28, 60, 20);
        solvePanel.add(progressHost);
        progressHost.setBounds(30, 58, 820, 6);


        solvePanel.add(counterLabel);
        counterLabel.setBounds(30, 74, 520, 18);
        solvePanel.add(questionCard);
        questionCard.setBounds(30, 104, 820, 442);

        badgeHost.setLayout(null);
        badgeHost.setOpaque(false);
        questionLabel.setFont(new java.awt.Font("Dialog", 1, 16));
        questionLabel.setForeground(new java.awt.Color(27, 35, 51));
        questionLabel.setText("");
        answerHost.setLayout(null);
        answerHost.setOpaque(false);
        questionCard.add(badgeHost);
        badgeHost.setBounds(18, 16, 420, 26);


        questionCard.add(questionLabel);
        questionLabel.setBounds(18, 54, 784, 64);
        questionCard.add(answerHost);
        answerHost.setBounds(18, 126, 784, 300);



        solvePanel.add(previousButton);
        previousButton.setBounds(30, 574, 90, 36);
        solvePanel.add(nextButton);
        nextButton.setBounds(128, 574, 90, 36);
        solvePanel.add(submitButton);
        submitButton.setBounds(720, 574, 130, 36);


    }// </editor-fold>//GEN-END:initComponents

    // ---------------------------------------------------------------
    // Hand written code. Everything below is outside the generated
    // blocks, so it survives opening the Design tab and saving.
    // The quiz cards, the question, the answer rows and the timer are
    // built here because they come from the data, not from the design.
    // ---------------------------------------------------------------

    /** Told when a quiz is submitted, so the dashboard can show the result. */
    public interface ResultListener {
        void quizFinished(QuizResult result);
    }

    private Student student;
    private ResultListener resultListener;

    private final ProgressBar progressBar =
            new ProgressBar(new java.awt.Color(0xE2E7F0), new java.awt.Color(0x9C1E9C));
    private final JLabel typeChip = chip("", new java.awt.Color(0xF4E6F4), new java.awt.Color(0x9C1E9C));
    private final JLabel pointsChip = chip("", new java.awt.Color(0xFDF3E2), new java.awt.Color(0xD98E0B));
    private final JPanel quizGrid = new JPanel(new GridLayout(0, 3, 35, 24));

    private Timer countdown;
    private int secondsLeft;

    public void setResultListener(ResultListener listener) {
        this.resultListener = listener;
    }

    private void initPage() {
        progressHost.setLayout(new BorderLayout());
        progressHost.add(progressBar, BorderLayout.CENTER);

        badgeHost.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 0));
        badgeHost.add(typeChip);
        badgeHost.add(pointsChip);

        quizGrid.setOpaque(false);
        quizListHost.setLayout(new BorderLayout());
        quizListHost.add(quizGrid, BorderLayout.NORTH);

        answerHost.setLayout(new BoxLayout(answerHost, BoxLayout.Y_AXIS));

        previousButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                goPrevious();
            }
        });
        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                goNext();
            }
        });
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                submitQuiz(true);
            }
        });

        listPanel.setVisible(true);
        solvePanel.setVisible(false);
    }

    /** Puts the purple of the other pages of the project on the design. */
    private void applyColors() {
        setBackground(new java.awt.Color(0xF4F6FB));

        listTitleLabel.setForeground(Theme.TEXT);
        listSubtitleLabel.setForeground(Theme.MUTED);
        quizTitleLabel.setForeground(Theme.TEXT);
        counterLabel.setForeground(Theme.MUTED);
        timeCaptionLabel.setForeground(Theme.MUTED);
        questionCard.setBackground(Theme.SURFACE);

        previousButton.setBackground(Theme.GREY);
        previousButton.setForeground(Theme.TEXT);
        nextButton.setBackground(Theme.PRIMARY_SOFT);
        nextButton.setForeground(Theme.PRIMARY);
        submitButton.setBackground(Theme.PRIMARY);
        submitButton.setForeground(java.awt.Color.WHITE);

        applyFonts(this);
    }

    /** Uses the same font as the other pages of the project. */
    private void applyFonts(java.awt.Component component) {
        java.awt.Font font = component.getFont();
        if (font != null) {
            component.setFont(new java.awt.Font(Theme.FAMILY, font.getStyle(), font.getSize()));
        }
        if (component instanceof java.awt.Container) {
            for (java.awt.Component child : ((java.awt.Container) component).getComponents()) {
                applyFonts(child);
            }
        }
    }

    private void showListState() {
        listPanel.setVisible(true);
        solvePanel.setVisible(false);
    }

    private void showSolveState() {
        listPanel.setVisible(false);
        solvePanel.setVisible(true);
    }

    /** Rebuilds the cards from QuizManager. */
    public void refreshQuizList() {
        quizGrid.removeAll();
        List<Quiz> quizzes = QuizManager.getInstance().getQuizzesFor(student);

        for (Quiz quiz : quizzes) {
            quizGrid.add(buildQuizCard(quiz));
        }
        if (quizzes.isEmpty()) {
            quizGrid.setLayout(new GridLayout(1, 1));
            JLabel empty = Theme.label("No quiz is available right now.", Theme.BODY, Theme.MUTED);
            quizGrid.add(empty);
        } else {
            quizGrid.setLayout(new GridLayout(0, 3, 35, 24));
        }
        quizGrid.revalidate();
        quizGrid.repaint();
    }

    private JPanel buildQuizCard(final Quiz quiz) {
        JPanel card = new Card();
        card.setLayout(new BorderLayout());
        card.setPreferredSize(new Dimension(250, 150));

        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));

        JLabel title = Theme.label(quiz.getTitle(), Theme.CARD_TITLE, Theme.TEXT);
        JLabel meta = Theme.label(quiz.getQuestionCount()
                + (quiz.getQuestionCount() == 1 ? " question" : " questions")
                + "   -   " + quiz.getTotalPoints() + " points", Theme.SMALL, Theme.MUTED);
        JLabel time = Theme.label("Time limit " + quiz.getTimeLimitMinutes() + " min",
                Theme.SMALL, Theme.MUTED);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        meta.setAlignmentX(Component.LEFT_ALIGNMENT);
        time.setAlignmentX(Component.LEFT_ALIGNMENT);

        info.add(title);
        info.add(Box.createVerticalStrut(6));
        info.add(meta);
        info.add(Box.createVerticalStrut(2));
        info.add(time);

        final String quizId = quiz.getId();
        JButton start = FlatButton.primary("Start");
        start.setFont(Theme.SMALL.deriveFont(Font.BOLD));
        start.setPreferredSize(new Dimension(100, 34));
        start.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                startQuiz(quizId);
            }
        });

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        buttonRow.setOpaque(false);
        buttonRow.add(start);

        card.add(info, BorderLayout.CENTER);
        card.add(buttonRow, BorderLayout.SOUTH);
        return card;
    }

    public void startQuiz(String quizId) {
        QuizManager manager = QuizManager.getInstance();
        if (manager.hasActiveAttempt()) {
            manager.cancelCurrentAttempt();
        }
        if (student == null) return;

        manager.startQuiz(quizId, student);
        QuizAttempt attempt = manager.getCurrentAttempt();
        if (attempt == null) return;

        if (attempt.getQuiz().getTimeLimitMinutes() > 0) {
            startTimer(attempt.getQuiz().getTimeLimitMinutes());
        } else {
            stopTimer();
            timerLabel.setText("--:--");
            timerLabel.setForeground(Theme.MUTED);
        }
        showQuestion();
        showSolveState();
    }

    private void showQuestion() {
        QuizAttempt attempt = QuizManager.getInstance().getCurrentAttempt();
        if (attempt == null) return;

        Question question = attempt.getCurrentQuestion();
        Quiz quiz = attempt.getQuiz();

        quizTitleLabel.setText(quiz.getTitle());
        counterLabel.setText("Question " + (attempt.getCurrentIndex() + 1)
                + " of " + quiz.getQuestionCount()
                + "   -   answered: " + attempt.getAnsweredCount());

        progressBar.setMaximum(quiz.getQuestionCount());
        progressBar.setValue(attempt.getCurrentIndex() + 1);

        typeChip.setText(question.getType().getLabel());
        pointsChip.setText(question.getPoints() + (question.getPoints() == 1 ? " point" : " points"));
        questionLabel.setText("<html><div style='width:760px'>" + escape(question.getText()) + "</div></html>");

        buildAnswerArea(question, attempt.getAnswer(question.getId()));

        previousButton.setEnabled(!attempt.isFirst());
        nextButton.setEnabled(!attempt.isLast());

        revalidate();
        repaint();
    }

    private void buildAnswerArea(Question question, String savedAnswer) {
        answerHost.removeAll();

        if (question.getType() == QuestionType.SHORT_ANSWER) {
            final JTextField field = new JTextField(savedAnswer);
            field.setFont(Theme.BODY_BIG);
            field.setForeground(Theme.TEXT);
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Theme.BORDER),
                    BorderFactory.createEmptyBorder(10, 12, 10, 12)));
            field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
            field.setAlignmentX(Component.LEFT_ALIGNMENT);
            field.getDocument().addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent e) { saveAnswer(field.getText()); }
                public void removeUpdate(DocumentEvent e) { saveAnswer(field.getText()); }
                public void changedUpdate(DocumentEvent e) { saveAnswer(field.getText()); }
            });
            answerHost.add(field);
            field.requestFocusInWindow();
        } else {
            ButtonGroup group = new ButtonGroup();
            List<String> choices = question.getChoices();
            for (int i = 0; i < choices.size(); i++) {
                String value = (question.getType() == QuestionType.MULTIPLE_CHOICE)
                        ? String.valueOf((char) ('A' + i))
                        : choices.get(i);
                String text = (question.getType() == QuestionType.MULTIPLE_CHOICE)
                        ? value + ".  " + choices.get(i)
                        : choices.get(i);
                answerHost.add(optionRow(group, value, text, value.equalsIgnoreCase(savedAnswer)));
                answerHost.add(Box.createVerticalStrut(8));
            }
        }
        answerHost.revalidate();
        answerHost.repaint();
    }

    private JPanel optionRow(ButtonGroup group, final String value, String text, boolean selected) {
        final JRadioButton radio = new JRadioButton();
        radio.setOpaque(false);
        radio.setFocusPainted(false);
        radio.setSelected(selected);
        group.add(radio);
        radio.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveAnswer(value);
            }
        });

        JLabel label = Theme.label(text, Theme.BODY_BIG, Theme.TEXT);

        JPanel row = new Card();
        row.setLayout(new BorderLayout(10, 0));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(11, 14, 11, 14)));
        row.add(radio, BorderLayout.WEST);
        row.add(label, BorderLayout.CENTER);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setCursor(new Cursor(Cursor.HAND_CURSOR));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));
        row.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                radio.setSelected(true);
                saveAnswer(value);
            }
        });
        return row;
    }

    private void saveAnswer(String answer) {
        QuizManager manager = QuizManager.getInstance();
        if (manager.getCurrentAttempt() == null) return;
        manager.answerCurrentQuestion(answer);

        QuizAttempt attempt = manager.getCurrentAttempt();
        counterLabel.setText("Question " + (attempt.getCurrentIndex() + 1)
                + " of " + attempt.getQuiz().getQuestionCount()
                + "   -   answered: " + attempt.getAnsweredCount());
    }

    public void goNext() {
        if (QuizManager.getInstance().moveNext()) {
            showQuestion();
        }
    }

    public void goPrevious() {
        if (QuizManager.getInstance().movePrevious()) {
            showQuestion();
        }
    }

    public void answerQuestion(String answer) {
        saveAnswer(answer);
        showQuestion();
    }

    public void submitQuiz(boolean askConfirmation) {
        QuizManager manager = QuizManager.getInstance();
        QuizAttempt attempt = manager.getCurrentAttempt();
        if (attempt == null) return;

        int unanswered = attempt.getQuiz().getQuestionCount() - attempt.getAnsweredCount();
        if (askConfirmation) {
            String message = unanswered > 0
                    ? "You still have " + unanswered + " unanswered question(s).\nSubmit the quiz anyway?"
                    : "Submit the quiz now?";
            int choice = JOptionPane.showConfirmDialog(this, message, "Submit quiz",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (choice != JOptionPane.YES_OPTION) return;
        }

        stopTimer();
        QuizResult result = manager.submitCurrentAttempt();

        showListState();
        refreshQuizList();

        if (resultListener != null) {
            resultListener.quizFinished(result);
        }
    }

    private void startTimer(int minutes) {
        stopTimer();
        secondsLeft = minutes * 60;
        updateTimerLabel();
        countdown = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                secondsLeft--;
                updateTimerLabel();
                if (secondsLeft <= 0) {
                    stopTimer();
                    submitQuiz(false);
                }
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

    private void updateTimerLabel() {
        int seconds = Math.max(0, secondsLeft);
        timerLabel.setText(String.format("%02d:%02d", seconds / 60, seconds % 60));
        timerLabel.setForeground(seconds <= 60 ? Theme.DANGER : Theme.AMBER);
    }

    private static String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private static JLabel chip(String text, java.awt.Color background, java.awt.Color foreground) {
        JLabel chip = new JLabel(text);
        chip.setFont(Theme.SMALL.deriveFont(Font.BOLD));
        chip.setForeground(foreground);
        chip.setOpaque(true);
        chip.setBackground(background);
        chip.setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));
        return chip;
    }

    /** Colours and fonts used by the parts built in code. */
    private static final class Theme {
        static final String FAMILY = "Segoe UI";
        static final Color TEXT = new Color(0x1B2333);
        static final Color MUTED = new Color(0x6B7488);
        static final Color SURFACE = Color.WHITE;
        static final Color PRIMARY = new Color(0x990099);
        static final Color PRIMARY_DARK = new Color(0x7A007A);
        static final Color PRIMARY_SOFT = new Color(0xF4E6F4);
        static final Color GREY = new Color(0xEDF0F6);
        static final Color BORDER = new Color(0xE2E7F0);
        static final Color DANGER = new Color(0xD93B45);
        static final Color AMBER = new Color(0xD98E0B);

        static final Font H3 = new Font(FAMILY, Font.BOLD, 14);
        static final Font CARD_TITLE = new Font(FAMILY, Font.BOLD, 14);
        static final Font BODY = new Font(FAMILY, Font.PLAIN, 14);
        static final Font BODY_BIG = new Font(FAMILY, Font.PLAIN, 16);
        static final Font SMALL = new Font(FAMILY, Font.PLAIN, 12);

        static JLabel label(String text, Font font, Color color) {
            JLabel label = new JLabel(text);
            label.setFont(font);
            label.setForeground(color);
            return label;
        }
    }

    /** A flat white card. */
    private static final class Card extends JPanel {
        Card() {
            setBackground(Theme.SURFACE);
            setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        }
    }

    /** A flat purple button. */
    private static final class FlatButton extends JButton {
        private final Color normal;
        private final Color hover;
        private final Color textColor;

        private FlatButton(String text, Color normal, Color hover, Color textColor) {
            super(text);
            this.normal = normal;
            this.hover = hover;
            this.textColor = textColor;
            setFont(Theme.H3);
            setForeground(textColor);
            setBackground(normal);
            setBorderPainted(false);
            setFocusPainted(false);
            setContentAreaFilled(true);
            setOpaque(true);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    if (isEnabled()) setBackground(FlatButton.this.hover);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    setBackground(isEnabled() ? FlatButton.this.normal : new Color(0xD5DAE5));
                }
            });
        }

        @Override
        public void setEnabled(boolean enabled) {
            super.setEnabled(enabled);
            setBackground(enabled ? normal : new Color(0xD5DAE5));
            setForeground(enabled ? textColor : new Color(0x8A93A6));
        }

        static FlatButton primary(String text) {
            return new FlatButton(text, Theme.PRIMARY, Theme.PRIMARY_DARK, Color.WHITE);
        }
    }

    /** A thin progress bar. */
    private static final class ProgressBar extends JPanel {
        private int value = 0;
        private int maximum = 1;
        private final Color track;
        private final Color fill;

        ProgressBar(Color track, Color fill) {
            this.track = track;
            this.fill = fill;
            setOpaque(false);
            setPreferredSize(new Dimension(100, 6));
            setMaximumSize(new Dimension(Integer.MAX_VALUE, 6));
        }

        void setMaximum(int maximum) {
            this.maximum = Math.max(1, maximum);
            repaint();
        }

        void setValue(int value) {
            this.value = value;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int height = getHeight();
            g2.setColor(track);
            g2.fillRect(0, 0, getWidth(), height);
            int width = (int) (getWidth() * Math.min(1.0, value * 1.0 / maximum));
            if (width > 0) {
                g2.setColor(fill);
                g2.fillRect(0, 0, Math.max(width, 3), height);
            }
            g2.dispose();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel listPanel;
    private javax.swing.JLabel listTitleLabel;
    private javax.swing.JLabel listSubtitleLabel;
    private javax.swing.JPanel quizListHost;
    private javax.swing.JPanel solvePanel;
    private javax.swing.JLabel quizTitleLabel;
    private javax.swing.JLabel timeCaptionLabel;
    private javax.swing.JLabel timerLabel;
    private javax.swing.JPanel progressHost;
    private javax.swing.JLabel counterLabel;
    private javax.swing.JPanel questionCard;
    private javax.swing.JPanel badgeHost;
    private javax.swing.JLabel questionLabel;
    private javax.swing.JPanel answerHost;
    private javax.swing.JButton previousButton;
    private javax.swing.JButton nextButton;
    private javax.swing.JButton submitButton;
    // End of variables declaration//GEN-END:variables
}
