import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

class InvalidAnswerException extends Exception {
    InvalidAnswerException(String message) {
        super(message);
    }
}

abstract class Question {
    protected final String text;
    protected final String correctAnswer;

    Question(String text, String correctAnswer) {
        this.text = text;
        this.correctAnswer = correctAnswer;
    }

    abstract String[] getOptions();

    abstract boolean checkAnswer(String userAnswer);
}

class MCQ extends Question {
    private final String[] options;

    MCQ(String text, String[] options, String correctAnswer) {
        super(text, correctAnswer);
        this.options = options;
    }

    @Override
    String[] getOptions() {
        return options;
    }

    @Override
    boolean checkAnswer(String userAnswer) {
        return correctAnswer.equalsIgnoreCase(userAnswer);
    }
}

class TrueFalse extends Question {
    TrueFalse(String text, String correctAnswer) {
        super(text, correctAnswer);
    }

    @Override
    String[] getOptions() {
        return new String[]{"True", "False"};
    }

    @Override
    boolean checkAnswer(String userAnswer) {
        return correctAnswer.equalsIgnoreCase(userAnswer);
    }
}

public class Exp12_OnlineExam extends JFrame {
    private final Question[] questions = {
        new MCQ("1. Which language is platform independent?",
                new String[]{"Java", "C", "Assembly", "HTML"}, "Java"),
        new TrueFalse("2. Java supports multiple inheritance through classes.",
                "False"),
        new MCQ("3. Which keyword is used for inheritance in Java?",
                new String[]{"implements", "extends", "import", "static"}, "extends"),
        new TrueFalse("4. JVM executes Java bytecode.",
                "True")
    };

    private final String[] answers = new String[questions.length];
    private int index = 0;

    private final JLabel questionLabel;
    private final JComboBox<String> optionsBox;
    private final JLabel statusLabel;
    private final JButton previousButton;
    private final JButton nextButton;

    public Exp12_OnlineExam() {
        setTitle("Online Examination System");
        setSize(620, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel heading = new JLabel("ONLINE EXAMINATION SYSTEM", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(2, 1, 8, 8));
        questionLabel = new JLabel();
        questionLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        optionsBox = new JComboBox<>();
        optionsBox.setFont(new Font("Arial", Font.PLAIN, 14));

        center.add(questionLabel);
        center.add(optionsBox);
        mainPanel.add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 5));
        previousButton = new JButton("Previous");
        nextButton = new JButton("Next");
        JButton submitButton = new JButton("Submit");
        statusLabel = new JLabel();

        bottom.add(previousButton);
        bottom.add(nextButton);
        bottom.add(submitButton);
        bottom.add(statusLabel);
        mainPanel.add(bottom, BorderLayout.SOUTH);

        add(mainPanel);

        previousButton.addActionListener(e -> {
            saveCurrentIfSelected();
            if (index > 0) {
                index--;
                showQuestion();
            }
        });

        nextButton.addActionListener(e -> {
            try {
                validateAndSaveAnswer();
                if (index < questions.length - 1) {
                    index++;
                    showQuestion();
                } else {
                    showError("This is the last question. Click Submit to finish.");
                }
            } catch (InvalidAnswerException ex) {
                showError(ex.getMessage());
            }
        });

        submitButton.addActionListener(e -> {
            try {
                validateAndSaveAnswer();

                for (int i = 0; i < answers.length; i++) {
                    if (answers[i] == null) {
                        throw new InvalidAnswerException(
                                "Please answer question " + (i + 1) + " before submitting.");
                    }
                }

                int score = 0;
                for (int i = 0; i < questions.length; i++) {
                    if (questions[i].checkAnswer(answers[i])) {
                        score++;
                    }
                }

                double percentage = (score * 100.0) / questions.length;
                String status = score >= (questions.length / 2.0) ? "PASS" : "FAIL";

                JOptionPane.showMessageDialog(
                        this,
                        "Exam Submitted!\n"
                                + "Score: " + score + " / " + questions.length + "\n"
                                + String.format("Percentage: %.1f%%%n", percentage)
                                + "Result: " + status,
                        "Exam Result",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();
            } catch (InvalidAnswerException ex) {
                showError(ex.getMessage());
            }
        });

        showQuestion();
    }

    private void showQuestion() {
        questionLabel.setText("<html><body style='width: 500px;'>"
                + questions[index].text + "</body></html>");
        optionsBox.removeAllItems();
        optionsBox.addItem("-- Select Answer --");

        for (String option : questions[index].getOptions()) {
            optionsBox.addItem(option);
        }

        if (answers[index] != null) {
            optionsBox.setSelectedItem(answers[index]);
        }

        previousButton.setEnabled(index > 0);
        nextButton.setEnabled(index < questions.length - 1);
        statusLabel.setText("Question " + (index + 1) + " of " + questions.length);
    }

    private void saveCurrentIfSelected() {
        String selected = (String) optionsBox.getSelectedItem();
        if (selected != null && !selected.equals("-- Select Answer --")) {
            answers[index] = selected;
        }
    }

    private void validateAndSaveAnswer() throws InvalidAnswerException {
        String selected = (String) optionsBox.getSelectedItem();
        if (selected == null || selected.equals("-- Select Answer --")) {
            throw new InvalidAnswerException("Please select an answer before proceeding.");
        }
        answers[index] = selected;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Exp12_OnlineExam().setVisible(true));
    }
}
