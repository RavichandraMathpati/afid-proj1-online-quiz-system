package quizsystem;

/**
 * Model class representing one quiz Question.
 * Maps to the `questions` table in the database.
 */
public class Question {

    private int id;
    private String question;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private char correctAnswer; // 'A', 'B', 'C', or 'D'

    // Default constructor
    public Question() {
    }

    // Constructor used when reading from DB
    public Question(int id, String question, String optionA, String optionB,
                    String optionC, String optionD, char correctAnswer) {
        this.id = id;
        this.question = question;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
    }

    // Constructor used when admin adds a new question (id auto-generated)
    public Question(String question, String optionA, String optionB,
                    String optionC, String optionD, char correctAnswer) {
        this.question = question;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
    }

    // ---------- Getters and Setters ----------

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }

    public String getOptionA() { return optionA; }
    public void setOptionA(String optionA) { this.optionA = optionA; }

    public String getOptionB() { return optionB; }
    public void setOptionB(String optionB) { this.optionB = optionB; }

    public String getOptionC() { return optionC; }
    public void setOptionC(String optionC) { this.optionC = optionC; }

    public String getOptionD() { return optionD; }
    public void setOptionD(String optionD) { this.optionD = optionD; }

    public char getCorrectAnswer() { return correctAnswer; }
    public void setCorrectAnswer(char correctAnswer) { this.correctAnswer = correctAnswer; }

    /**
     * Returns the question formatted for display in the console
     * (without revealing the correct answer).
     */
    public String displayForQuiz() {
        return "Q" + id + ". " + question + "\n"
             + "   A) " + optionA + "\n"
             + "   B) " + optionB + "\n"
             + "   C) " + optionC + "\n"
             + "   D) " + optionD;
    }

    @Override
    public String toString() {
        // Used by the admin "View All Questions" feature - shows correct answer
        return "Q" + id + ". " + question + "\n"
             + "   A) " + optionA + "\n"
             + "   B) " + optionB + "\n"
             + "   C) " + optionC + "\n"
             + "   D) " + optionD + "\n"
             + "   Correct Answer: " + correctAnswer;
    }
}
