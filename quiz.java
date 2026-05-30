import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// A class to represent a Quiz Question
class Question {
    String questionText;
    String[] options;
    int correctOption; // 1-based index for the correct answer

    public Question(String questionText, String[] options, int correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }
}

/* Name of the class has to be "Main" only if the score/compiler requires it, 
   which is standard for CodeChef. */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Question> quizBank = new ArrayList<>();

        // Populating the quiz database
        quizBank.add(new Question(
            "Which component is used to compile, debug and execute the Java program?",
            new String[]{"1. JRE", "2. JIT", "3. JDK", "4. JVM"}, 3
        ));
        
        quizBank.add(new Question(
            "Which environment variable is used to set the java path?",
            new String[]{"1. CLASSPATH", "2. JAVA_HOME", "3. JAVA", "4. PATH"}, 2
        ));

        quizBank.add(new Question(
            "Which of these cannot be used for a variable name in Java?",
            new String[]{"1. identifier", "2. keyword", "3. total_count", "4. none of the above"}, 2
        ));

        int totalQuestions = quizBank.size();
        int score = 0;

        System.out.println("=== STARTING THE JAVA QUIZ ===");
        System.out.println("Total Questions: " + totalQuestions + "\n");

        // Loop through each question
        for (int i = 0; i < totalQuestions; i++) {
            Question currentQuestion = quizBank.get(i);
            
            // Print Question
            System.out.println("Q" + (i + 1) + ": " + currentQuestion.questionText);
            
            // Print Options
            for (String option : currentQuestion.options) {
                System.out.println(option);
            }
            
            // Take Input
            System.out.print("Your Answer (Enter option number 1-4): ");
            int userAnswer = 0;
            
            // Input validation to ensure an integer is entered
            if (scanner.hasNextInt()) {
                userAnswer = scanner.nextInt();
            } else {
                scanner.next(); // clear invalid input
            }

            // Check Answer
            if (userAnswer == currentQuestion.correctOption) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! The correct answer was option " + currentQuestion.correctOption + ".\n");
            }
        }

        // Final Score Display
        System.out.println("=== QUIZ OVER ===");
        System.out.println("Your Final Score: " + score + "/" + totalQuestions);
        
        // Simple performance logic
        double percentage = ((double) score / totalQuestions) * 100;
        System.out.print("Performance: ");
        if (percentage == 100) {
            System.out.println("Perfect Score!");
        } else if (percentage >= 60) {
            System.out.println("Good Job!");
        } else {
            System.out.println("Better luck next time!");
        }

        scanner.close();
    }
}