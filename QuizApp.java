import java.util.Scanner;

class Question {
    String questionText;
    String[] options;
    char correctAnswer;

    // Constructor
    public Question(String questionText, String[] options, char correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Method to display question
    public void displayQuestion() {
        System.out.println(questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println((char)('A' + i) + ") " + options[i]);
        }
    }

    // Method to check answer
    public boolean checkAnswer(char userAnswer) {
        return Character.toUpperCase(userAnswer) == correctAnswer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create quiz questions
        Question[] questions = {
            new Question("Which language is used for Android development?",
                         new String[]{"Java", "Swift", "Kotlin", "C#"}, 'C'),
            new Question("Which company developed Java?",
                         new String[]{"Microsoft", "Sun Microsystems", "Google", "Oracle"}, 'B'),
            new Question("What does HTML stand for?",
                         new String[]{"Hyper Text Markup Language", "High Transfer Markup Language", 
                                      "Hyperlink and Text Mark Language", "Home Tool Markup Language"}, 'A'),
            new Question("Which keyword is used to inherit a class in Java?",
                         new String[]{"this", "super", "extends", "implements"}, 'C'),
            new Question("What is the size of int in Java?",
                         new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on OS"}, 'B')
        };

        int score = 0;

        System.out.println("===== Welcome to the Online Quiz App =====\n");

        // Ask each question
        for (int i = 0; i < questions.length; i++) {
            System.out.println("Q" + (i+1) + ":");
            questions[i].displayQuestion();
            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = sc.next().charAt(0);

            if (questions[i].checkAnswer(userAnswer)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer is: " + questions[i].correctAnswer + "\n");
            }
        }

        // Final Result
        System.out.println("===== Quiz Finished! =====");
        System.out.println("Your Score: " + score + "/" + questions.length);

        if (score == questions.length) {
            System.out.println("🎉 Excellent! You got all correct!");
        } else if (score >= 3) {
            System.out.println("👍 Good job! Keep practicing.");
        } else {
            System.out.println("📘 Keep learning! You can do better.");
        }

        sc.close();
    }
}
