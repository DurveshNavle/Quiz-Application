
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    Scanner sc = new Scanner(System.in);

    ArrayList<Question> questions = new ArrayList<>();
    ArrayList<Player> leaderboard = new ArrayList<>();

    // Add questions to the quiz
    public void loadQuestions() {

        questions.add(new Question(
            "Which language is used for Android development?",
            new String[]{"Python", "Java", "HTML", "C"},
            2
        ));

        questions.add(new Question(
            "Which keyword is used to create an object in Java?",
            new String[]{"class", "new", "static", "void"},
            2
        ));

        questions.add(new Question(
            "Which data type stores whole numbers?",
            new String[]{"int", "double", "boolean", "char"},
            1
        ));

        questions.add(new Question(
            "Which concept allows code reusability?",
            new String[]{"Encapsulation", "Inheritance",
                          "Abstraction", "Polymorphism"},
            2
        ));

        questions.add(new Question(
            "Which collection allows dynamic storage of elements?",
            new String[]{"Array", "ArrayList", "String", "int"},
            2
        ));
    }

    // Start quiz
    public void startQuiz() {

        System.out.print("\nEnter your name: ");
        String name = sc.nextLine();

        int score = 0;

        System.out.println("\n========== QUIZ STARTED ==========");

        for (int i = 0; i < questions.size(); i++) {

            Question q = questions.get(i);

            System.out.println("\nQ" + (i + 1) + ". " + q.getQuestion());

            String[] options = q.getOptions();

            for (int j = 0; j < options.length; j++) {
                System.out.println((j + 1) + ". " + options[j]);
            }

            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt();

            if (answer == q.getCorrectAnswer()) {
                System.out.println("Correct answer!");
                score++;
            } else {
                System.out.println("Wrong answer!");
                System.out.println("Correct answer: "
                    + options[q.getCorrectAnswer() - 1]);
            }
        }

        System.out.println("\n========== QUIZ RESULT ==========");
        System.out.println("Player: " + name);
        System.out.println("Your Score: " + score + "/" + questions.size());

        leaderboard.add(new Player(name, score));

        sc.nextLine();
    }

    // Display leaderboard
    public void displayLeaderboard() {

        System.out.println("\n========== LEADERBOARD ==========");

        if (leaderboard.isEmpty()) {
            System.out.println("No players yet!");
            return;
        }

        // Sort players by score
        for (int i = 0; i < leaderboard.size(); i++) {

            for (int j = i + 1; j < leaderboard.size(); j++) {

                if (leaderboard.get(i).getScore()
                    < leaderboard.get(j).getScore()) {

                    Player temp = leaderboard.get(i);
                    leaderboard.set(i, leaderboard.get(j));
                    leaderboard.set(j, temp);
                }
            }
        }

        for (int i = 0; i < leaderboard.size(); i++) {

            Player p = leaderboard.get(i);

            System.out.println((i + 1) + ". "
                + p.getName() + " - " + p.getScore());
        }
    }

    // Main method
    public static void main(String[] args) {

        Main obj = new Main();

        obj.loadQuestions();

        int choice;

        do {
            System.out.println("\n========== QUIZ APPLICATION ==========");
            System.out.println("1. Start Quiz");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = obj.sc.nextInt();
            obj.sc.nextLine();

            switch (choice) {

                case 1:
                    obj.startQuiz();
                    break;

                case 2:
                    obj.displayLeaderboard();
                    break;

                case 3:
                    System.out.println("Thank you for playing!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 3);

        obj.sc.close();
    }
}
