 package com.onlinequizsystem.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.Scrollable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class QuizResultPage extends javax.swing.JPanel {

    public QuizResultPage() {
        initComponents();
        initPage();
        applyColors();
    }

    public QuizResultPage(Student student) {
        initComponents();
        initPage();
        applyColors();
        this.student = student;
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        summaryCard = new javax.swing.JPanel();
        scoreLabel = new javax.swing.JLabel();
        scoreCaptionLabel = new javax.swing.JLabel();
        quizTitleLabel = new javax.swing.JLabel();
        finishedLabel = new javax.swing.JLabel();
        gradeChip = new javax.swing.JLabel();
        statusChip = new javax.swing.JLabel();
        correctChip = new javax.swing.JLabel();
        reviewTitleLabel = new javax.swing.JLabel();
        reviewHost = new javax.swing.JPanel();

        setBackground(new java.awt.Color(244, 246, 251));
        setLayout(null);

        titleLabel.setFont(new java.awt.Font("Dialog", 1, 24));
        titleLabel.setForeground(new java.awt.Color(27, 35, 51));
        titleLabel.setText("Quiz Result");
        subtitleLabel.setFont(new java.awt.Font("Dialog", 0, 14));
        subtitleLabel.setForeground(new java.awt.Color(107, 116, 136));
        subtitleLabel.setText("Your score, your grade and the answer review.");
        summaryCard.setLayout(null);
        summaryCard.setBackground(new java.awt.Color(255, 255, 255));
        reviewTitleLabel.setFont(new java.awt.Font("Dialog", 1, 14));
        reviewTitleLabel.setForeground(new java.awt.Color(27, 35, 51));
        reviewTitleLabel.setText("Answer review");
        reviewHost.setLayout(null);
        reviewHost.setOpaque(false);
        this.add(titleLabel);
        titleLabel.setBounds(30, 26, 300, 34);
        this.add(subtitleLabel);
        subtitleLabel.setBounds(30, 66, 520, 20);
        this.add(summaryCard);
        summaryCard.setBounds(30, 104, 820, 150);

        scoreLabel.setFont(new java.awt.Font("Dialog", 1, 46));
        scoreLabel.setForeground(new java.awt.Color(24, 165, 108));
        scoreLabel.setText("75%");
        scoreCaptionLabel.setFont(new java.awt.Font("Dialog", 0, 14));
        scoreCaptionLabel.setForeground(new java.awt.Color(107, 116, 136));
        scoreCaptionLabel.setText("Score: 9 / 12 points");
        quizTitleLabel.setFont(new java.awt.Font("Dialog", 1, 18));
        quizTitleLabel.setForeground(new java.awt.Color(27, 35, 51));
        quizTitleLabel.setText("Quiz Title");
        finishedLabel.setFont(new java.awt.Font("Dialog", 0, 14));
        finishedLabel.setForeground(new java.awt.Color(107, 116, 136));
        finishedLabel.setText("Finished today at 03:10   -   8 questions");
        gradeChip.setBackground(new java.awt.Color(244, 230, 244));
        gradeChip.setFont(new java.awt.Font("Dialog", 1, 12));
        gradeChip.setForeground(new java.awt.Color(156, 30, 156));
        gradeChip.setOpaque(true);
        gradeChip.setText("Grade B");
        statusChip.setBackground(new java.awt.Color(227, 246, 237));
        statusChip.setFont(new java.awt.Font("Dialog", 1, 12));
        statusChip.setForeground(new java.awt.Color(24, 165, 108));
        statusChip.setOpaque(true);
        statusChip.setText("Passed");
        correctChip.setBackground(new java.awt.Color(237, 240, 246));
        correctChip.setFont(new java.awt.Font("Dialog", 1, 12));
        correctChip.setForeground(new java.awt.Color(27, 35, 51));
        correctChip.setOpaque(true);
        correctChip.setText("5 correct");
        summaryCard.add(scoreLabel);
        scoreLabel.setBounds(18, 20, 190, 56);
        summaryCard.add(scoreCaptionLabel);
        scoreCaptionLabel.setBounds(18, 84, 200, 20);
        summaryCard.add(quizTitleLabel);
        quizTitleLabel.setBounds(232, 24, 420, 26);
        summaryCard.add(finishedLabel);
        finishedLabel.setBounds(232, 54, 520, 20);
        summaryCard.add(gradeChip);
        gradeChip.setBounds(232, 86, 88, 24);
        summaryCard.add(statusChip);
        statusChip.setBounds(328, 86, 82, 24);
        summaryCard.add(correctChip);
        correctChip.setBounds(418, 86, 100, 24);

        this.add(reviewTitleLabel);
        reviewTitleLabel.setBounds(30, 270, 500, 20);
        this.add(reviewHost);
        reviewHost.setBounds(30, 294, 820, 306);



    }// </editor-fold>//GEN-END:initComponents

    // ---------------------------------------------------------------
    // Hand written code. Everything below is outside the generated
    // blocks, so it survives opening the Design tab and saving.
    // The review rows and the results table are built here because
    // they come from the data, not from the design.
    // ---------------------------------------------------------------

    /** Told when the student wants to go back to the quiz list. */
    public interface TakeQuizListener {
        void openTakeQuiz();
    }

    private Student student;
    private TakeQuizListener takeQuizListener;

    private final ScrollablePanel body = new ScrollablePanel();
    private JScrollPane scroll;

    public void setTakeQuizListener(TakeQuizListener listener) {
        this.takeQuizListener = listener;
    }

    private void initPage() {
        gradeChip.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        statusChip.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        correctChip.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));

        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);

        scroll = new JScrollPane(body);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getViewport().setBackground(new java.awt.Color(0xF4F6FB));
        scroll.setBackground(new java.awt.Color(0xF4F6FB));
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        reviewHost.setLayout(new BorderLayout());
        reviewHost.add(scroll, BorderLayout.CENTER);

        showEmptyState();
    }

    /** Puts the purple of the other pages of the project on the design. */
    private void applyColors() {
        setBackground(new java.awt.Color(0xF4F6FB));

        titleLabel.setForeground(Theme.TEXT);
        subtitleLabel.setForeground(Theme.MUTED);
        reviewTitleLabel.setForeground(Theme.TEXT);
        summaryCard.setBackground(Theme.SURFACE);
        quizTitleLabel.setForeground(Theme.TEXT);
        finishedLabel.setForeground(Theme.MUTED);
        scoreCaptionLabel.setForeground(Theme.MUTED);

        gradeChip.setOpaque(true);
        gradeChip.setBackground(Theme.PRIMARY_SOFT);
        gradeChip.setForeground(Theme.PRIMARY);
        correctChip.setOpaque(true);
        correctChip.setBackground(Theme.GREY);
        correctChip.setForeground(Theme.TEXT);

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

    /** Opens the newest result of the student, or the empty message if there is none. */
    public void showLastResult() {
        if (student == null) {
            showEmptyState();
            return;
        }
        QuizResult latest = ScoreManager.getInstance().getLatestResult(student);
        if (latest == null) {
            showEmptyState();
        } else {
            showResult(latest);
        }
    }

    private void showEmptyState() {
        summaryCard.setVisible(false);
        reviewTitleLabel.setVisible(false);
        reviewHost.setBounds(30, 104, 820, 496);

        body.removeAll();
        JPanel card = new Card();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 190));

        JLabel text = Theme.label("You have not finished a quiz yet.", Theme.H2, Theme.TEXT);
        JLabel hint = Theme.label("Open Take Quiz, answer the questions and press Submit. "
                + "Your result will appear here.", Theme.BODY, Theme.MUTED);
        text.setAlignmentX(Component.LEFT_ALIGNMENT);
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton go = FlatButton.primary("Go to Take Quiz");
        go.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTakeQuiz();
            }
        });
        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        buttonRow.setOpaque(false);
        buttonRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonRow.add(go);

        card.add(text);
        card.add(Box.createVerticalStrut(6));
        card.add(hint);
        card.add(Box.createVerticalStrut(18));
        card.add(buttonRow);

        body.add(card);
        body.revalidate();
        body.repaint();
    }

    public void scrollBy(int pixels) {
        JScrollBar bar = scroll.getVerticalScrollBar();
        bar.setValue(bar.getValue() + pixels);
    }

    public void showResult(QuizResult result) {
        summaryCard.setVisible(true);
        reviewTitleLabel.setVisible(true);
        reviewHost.setBounds(30, 294, 820, 306);

        reviewTitleLabel.setText("Answer review (" + result.getCorrectCount() + " of "
                + result.getMarkedCount() + " correct)");
        scoreLabel.setText(result.getPercentage() + "%");
        scoreLabel.setForeground(result.isPassed() ? Theme.SUCCESS : Theme.DANGER);
        scoreCaptionLabel.setText("Score: " + result.getScore() + " / " + result.getTotalPoints()
                + " points");
        quizTitleLabel.setText(result.getQuiz().getTitle());
        finishedLabel.setText("Finished " + result.getFinishedAtText()
                + "   -   " + result.getQuiz().getQuestionCount() + " questions");
        gradeChip.setText("Grade " + result.getGrade());
        statusChip.setText(result.isPassed() ? "Passed" : "Failed");
        statusChip.setBackground(result.isPassed() ? Theme.SUCCESS_SOFT : Theme.DANGER_SOFT);
        statusChip.setForeground(result.isPassed() ? Theme.SUCCESS : Theme.DANGER);
        correctChip.setText(result.getCorrectCount() + " correct");

        body.removeAll();
        for (AnswerRecord record : result.getRecords()) {
            body.add(reviewRow(record));
            body.add(Box.createVerticalStrut(10));
        }

        body.add(Box.createVerticalStrut(8));
        body.add(sectionTitle("Your previous results"));
        body.add(Box.createVerticalStrut(10));
        body.add(historyTable());

        JButton again = FlatButton.primary("Take another quiz");
        again.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openTakeQuiz();
            }
        });
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.add(again);
        body.add(Box.createVerticalStrut(18));
        body.add(row);

        body.revalidate();
        body.repaint();
        scroll.getVerticalScrollBar().setValue(0);
    }

    private void openTakeQuiz() {
        if (takeQuizListener != null) {
            takeQuizListener.openTakeQuiz();
        }
    }

    private JLabel sectionTitle(String text) {
        JLabel label = Theme.label(text, Theme.H3, Theme.TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JPanel reviewRow(AnswerRecord record) {
        JPanel row = new Card();
        row.setLayout(new BorderLayout(14, 0));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        JLabel icon = new JLabel(!record.isKnown() ? "\u2022"
                : (record.isCorrect() ? "\u2714" : "\u2718"));
        icon.setFont(new Font("Dialog", Font.BOLD, 20));
        icon.setForeground(!record.isKnown() ? Theme.MUTED
                : (record.isCorrect() ? Theme.SUCCESS : Theme.DANGER));
        icon.setPreferredSize(new Dimension(28, 28));
        icon.setVerticalAlignment(JLabel.TOP);

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        JLabel question = Theme.label("<html><div style='width:700px'>" + escape(record.getQuestionText())
                + "</div></html>", Theme.BODY, Theme.TEXT);
        question.setAlignmentX(Component.LEFT_ALIGNMENT);

        String givenText = record.getGivenAnswer().trim().isEmpty()
                ? "Your answer: (not answered)"
                : "Your answer: " + record.getGivenAnswer();
        JLabel given = Theme.label(givenText, Theme.SMALL,
                !record.isKnown() ? Theme.MUTED
                        : (record.isCorrect() ? Theme.SUCCESS : Theme.DANGER));
        given.setAlignmentX(Component.LEFT_ALIGNMENT);

        text.add(question);
        text.add(Box.createVerticalStrut(4));
        text.add(given);

        if (record.isKnown() && !record.isCorrect()) {
            JLabel correct = Theme.label("Correct answer: " + record.getCorrectAnswer(), Theme.SMALL,
                    Theme.MUTED);
            correct.setAlignmentX(Component.LEFT_ALIGNMENT);
            text.add(Box.createVerticalStrut(2));
            text.add(correct);
        }

        if (!record.isKnown()) {
            JLabel note = Theme.label("Written answer, not marked automatically.", Theme.SMALL,
                    Theme.MUTED);
            note.setAlignmentX(Component.LEFT_ALIGNMENT);
            text.add(Box.createVerticalStrut(2));
            text.add(note);
        }

        JLabel points = Theme.label("+" + record.getEarnedPoints() + " / " + record.getPoints(),
                Theme.SMALL, record.isCorrect() ? Theme.SUCCESS : Theme.MUTED);

        row.add(icon, BorderLayout.WEST);
        row.add(text, BorderLayout.CENTER);
        row.add(points, BorderLayout.EAST);
        return row;
    }

    private JPanel historyTable() {
        String[] columns = {"Quiz", "Score", "Percentage", "Grade", "Status", "Finished"};
        List<QuizResult> results = student == null
                ? new java.util.ArrayList<QuizResult>()
                : ScoreManager.getInstance().getResultsFor(student);

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (QuizResult result : results) {
            model.addRow(new Object[]{
                    result.getQuiz().getTitle(),
                    result.getScore() + " / " + result.getTotalPoints(),
                    result.getPercentage() + "%",
                    result.getGrade(),
                    result.getStatusText(),
                    result.getShortDateText()});
        }

        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.getColumnModel().getColumn(0).setPreferredWidth(190);
        table.getColumnModel().getColumn(1).setPreferredWidth(80);
        table.getColumnModel().getColumn(2).setPreferredWidth(95);
        table.getColumnModel().getColumn(3).setPreferredWidth(65);
        table.getColumnModel().getColumn(4).setPreferredWidth(80);
        table.getColumnModel().getColumn(5).setPreferredWidth(130);
        table.setFont(Theme.BODY);
        table.setForeground(Theme.TEXT);
        table.setGridColor(Theme.BORDER);
        table.setShowVerticalLines(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(Theme.H3);
        table.getTableHeader().setBackground(new Color(0xF7F9FD));
        table.getTableHeader().setForeground(Theme.TEXT);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean selected,
                                                           boolean focused, int row, int column) {
                Component component = super.getTableCellRendererComponent(t, value, selected, focused, row, column);
                if (!selected) {
                    component.setBackground(row % 2 == 0 ? Theme.SURFACE : new Color(0xFAFBFE));
                    component.setForeground(Theme.TEXT);
                }
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return component;
            }
        });

        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        tableScroll.getViewport().setBackground(Theme.SURFACE);

        JPanel card = new Card();
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        card.add(tableScroll, BorderLayout.CENTER);
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        int rows = Math.max(results.size(), 1);
        int height = 58 + rows * 28;
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
        card.setPreferredSize(new Dimension(600, height));
        return card;
    }

    private static String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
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
        static final Color SUCCESS = new Color(0x18A56C);
        static final Color SUCCESS_SOFT = new Color(0xE3F6ED);
        static final Color DANGER = new Color(0xD93B45);
        static final Color DANGER_SOFT = new Color(0xFBE8E9);
        static final Color BORDER = new Color(0xE2E7F0);

        static final Font H2 = new Font(FAMILY, Font.BOLD, 18);
        static final Font H3 = new Font(FAMILY, Font.BOLD, 14);
        static final Font BODY = new Font(FAMILY, Font.PLAIN, 14);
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

        static FlatButton primary(String text) {
            return new FlatButton(text, Theme.PRIMARY, Theme.PRIMARY_DARK, Color.WHITE);
        }
    }

    /** A panel that always takes the width of the scroll area. */
    private static final class ScrollablePanel extends JPanel implements Scrollable {

        ScrollablePanel() {
            setOpaque(false);
        }

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 16;
        }

        @Override
        public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
            return 120;
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel subtitleLabel;
    private javax.swing.JPanel summaryCard;
    private javax.swing.JLabel scoreLabel;
    private javax.swing.JLabel scoreCaptionLabel;
    private javax.swing.JLabel quizTitleLabel;
    private javax.swing.JLabel finishedLabel;
    private javax.swing.JLabel gradeChip;
    private javax.swing.JLabel statusChip;
    private javax.swing.JLabel correctChip;
    private javax.swing.JLabel reviewTitleLabel;
    private javax.swing.JPanel reviewHost;
    // End of variables declaration//GEN-END:variables
}
