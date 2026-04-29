package quizsystem;

import java.util.List;
import java.util.Scanner;

/**
 * Entry point for the Online Quiz System.
 *
 * Provides a menu-driven console interface for both Admins and Users.
 * Admin can add / view / delete questions.
 * User can register, login, take a quiz, and view past scores.
 */
public class Main {

    private static final QuizDAO dao = new QuizDAO();
    private static final Scanner scanner = new Scanner(System.in);

    // Currently logged-in user (null when no one is logged in)
    private static User currentUser = null;

    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("        ONLINE QUIZ SYSTEM (JDBC)");
        System.out.println("============================================");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    adminMenu();
                    break;
                case 2:
                    userMenu();
                    break;
                case 3:
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        DBConnection.closeConnection();
        scanner.close();
    }

    // ============================================================
    // MAIN MENU
    // ============================================================

    private static void printMainMenu() {
        System.out.println();
        System.out.println("--------------- MAIN MENU ---------------");
        System.out.println("1. Admin");
        System.out.println("2. User");
        System.out.println("3. Exit");
        System.out.println("-----------------------------------------");
    }

    // ============================================================
    // ADMIN MENU
    // ============================================================

    private static void adminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--------------- ADMIN MENU --------------");
            System.out.println("1. Add Question");
            System.out.println("2. View All Questions");
            System.out.println("3. Delete Question");
            System.out.println("4. Back to Main Menu");
            System.out.println("-----------------------------------------");

            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    addQuestion();
                    break;
                case 2:
                    viewAllQuestions();
                    break;
                case 3:
                    deleteQuestion();
                    break;
                case 4:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addQuestion() {
        System.out.println("\n--- Add New Question ---");
        String text     = readNonEmpty("Question text: ");
        String optionA  = readNonEmpty("Option A: ");
        String optionB  = readNonEmpty("Option B: ");
        String optionC  = readNonEmpty("Option C: ");
        String optionD  = readNonEmpty("Option D: ");
        char correct    = readOption("Correct answer (A/B/C/D): ");

        Question q = new Question(text, optionA, optionB, optionC, optionD, correct);
        if (dao.addQuestion(q)) {
            System.out.println("Question added successfully with ID: " + q.getId());
        } else {
            System.out.println("Failed to add question.");
        }
    }

    private static void viewAllQuestions() {
        System.out.println("\n--- All Questions ---");
        List<Question> list = dao.getAllQuestions();
        if (list.isEmpty()) {
            System.out.println("No questions found.");
            return;
        }
        for (Question q : list) {
            System.out.println();
            System.out.println(q);
        }
    }

    private static void deleteQuestion() {
        System.out.println("\n--- Delete Question ---");
        int id = readInt("Enter Question ID to delete: ");
        if (dao.deleteQuestion(id)) {
            System.out.println("Question deleted successfully.");
        } else {
            System.out.println("Failed to delete. Check the ID and try again.");
        }
    }

    // ============================================================
    // USER MENU
    // ============================================================

    private static void userMenu() {
        boolean back = false;
        while (!back) {
            System.out.println();
            System.out.println("--------------- USER MENU ---------------");
            if (currentUser == null) {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Back to Main Menu");
                System.out.println("-----------------------------------------");
                int choice = readInt("Enter your choice: ");
                switch (choice) {
                    case 1: registerUser(); break;
                    case 2: loginUser();    break;
                    case 3: back = true;    break;
                    default: System.out.println("Invalid choice.");
                }
            } else {
                System.out.println("Logged in as: " + currentUser.getUsername());
                System.out.println("1. Take Quiz");
                System.out.println("2. View My Scores");
                System.out.println("3. Logout");
                System.out.println("4. Back to Main Menu");
                System.out.println("-----------------------------------------");
                int choice = readInt("Enter your choice: ");
                switch (choice) {
                    case 1: takeQuiz();         break;
                    case 2: viewMyScores();     break;
                    case 3:
                        System.out.println("Logged out: " + currentUser.getUsername());
                        currentUser = null;
                        break;
                    case 4: back = true;        break;
                    default: System.out.println("Invalid choice.");
                }
            }
        }
    }

    private static void registerUser() {
        System.out.println("\n--- Register New User ---");
        String username = readNonEmpty("Choose a username: ");
        String password = readNonEmpty("Choose a password: ");

        User user = new User(username, password);
        if (dao.registerUser(user)) {
            System.out.println("Registration successful! Your user ID is " + user.getId());
        } else {
            System.out.println("Registration failed.");
        }
    }

    private static void loginUser() {
        System.out.println("\n--- Login ---");
        String username = readNonEmpty("Username: ");
        String password = readNonEmpty("Password: ");

        User user = dao.loginUser(username, password);
        if (user != null) {
            currentUser = user;
            System.out.println("Welcome, " + user.getUsername() + "!");
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    private static void takeQuiz() {
        System.out.println("\n--- Quiz Time! ---");
        List<Question> questions = dao.getAllQuestions();
        if (questions.isEmpty()) {
            System.out.println("No questions available. Ask an admin to add some.");
            return;
        }

        int score = 0;
        int total = questions.size();

        for (Question q : questions) {
            System.out.println();
            System.out.println(q.displayForQuiz());
            char answer = readOption("Your answer (A/B/C/D): ");
            if (answer == Character.toUpperCase(q.getCorrectAnswer())) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong. Correct answer was: " + q.getCorrectAnswer());
            }
        }

        System.out.println();
        System.out.println("=========================================");
        System.out.println("Quiz finished!");
        System.out.println("Your score: " + score + " / " + total);
        System.out.println("=========================================");

        // Save score in DB
        if (dao.saveScore(currentUser.getId(), score)) {
            System.out.println("Score saved.");
        } else {
            System.out.println("Could not save score.");
        }
    }

    private static void viewMyScores() {
        System.out.println("\n--- Your Past Scores ---");
        List<Integer> scores = dao.getScoresForUser(currentUser.getId());
        if (scores.isEmpty()) {
            System.out.println("You have not taken any quizzes yet.");
            return;
        }
        int attempt = 1;
        for (Integer s : scores) {
            System.out.println("Attempt " + attempt + ": " + s);
            attempt++;
        }
    }

    // ============================================================
    // INPUT HELPERS
    // ============================================================

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Value cannot be empty.");
        }
    }

    /** Reads a single character A, B, C or D (case-insensitive). */
    private static char readOption(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().toUpperCase();
            if (line.length() == 1) {
                char c = line.charAt(0);
                if (c == 'A' || c == 'B' || c == 'C' || c == 'D') {
                    return c;
                }
            }
            System.out.println("Please enter A, B, C, or D.");
        }
    }
}
