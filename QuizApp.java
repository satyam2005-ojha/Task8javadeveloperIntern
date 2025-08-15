import java.util.*;

class Question {
    private String questionText;
    private List<String> options;
    private int correctOptionIndex;

    public Question(String questionText, List<String> options, int correctOptionIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
    }

    public void displayQuestion() {
        System.out.println(questionText);
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ") " + options.get(i));
        }
    }

    public boolean checkAnswer(int userChoice) {
        return userChoice == correctOptionIndex + 1;
    }

    public String getCorrectAnswer() {
        return options.get(correctOptionIndex);
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 10 Core Java Questions
        List<Question> quiz = new ArrayList<>();
        quiz.add(new Question("Which keyword is used to create a subclass in Java?",
                Arrays.asList("super", "extends", "implements", "inherit"), 1));
        quiz.add(new Question("Which method is the entry point of a Java program?",
                Arrays.asList("start()", "main()", "run()", "init()"), 1));
        quiz.add(new Question("Which data type is used to store a single character in Java?",
                Arrays.asList("char", "String", "Character", "byte"), 0));
        quiz.add(new Question("Which keyword is used to prevent a class from being inherited?",
                Arrays.asList("static", "const", "final", "private"), 2));
        quiz.add(new Question("Which of the following is not a primitive data type in Java?",
                Arrays.asList("int", "float", "boolean", "String"), 3));
        quiz.add(new Question("Which collection class allows duplicates and maintains insertion order?",
                Arrays.asList("HashSet", "TreeSet", "ArrayList", "HashMap"), 2));
        quiz.add(new Question("Which exception is thrown when dividing by zero in Java (integers)?",
                Arrays.asList("NullPointerException", "ArithmeticException", "NumberFormatException", "IndexOutOfBoundsException"), 1));
        quiz.add(new Question("Which keyword is used to refer to the parent class constructor?",
                Arrays.asList("this", "parent", "super", "base"), 2));
        quiz.add(new Question("Which package contains the Scanner class in Java?",
                Arrays.asList("java.io", "java.util", "java.net", "java.lang"), 1));
        quiz.add(new Question("Which concept in Java allows multiple methods with the same name but different parameters?",
                Arrays.asList("Method Overriding", "Method Overloading", "Encapsulation", "Polymorphism"), 1));

        int score = 0;

        System.out.println("===== Welcome to the Core Java Quiz =====");
        System.out.println("You have " + quiz.size() + " questions.\n");

        for (int i = 0; i < quiz.size(); i++) {
            System.out.println("Q" + (i + 1) + ": ");
            quiz.get(i).displayQuestion();

            System.out.print("Enter your choice (1-4): ");
            int userChoice = sc.nextInt();

            if (quiz.get(i).checkAnswer(userChoice)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + quiz.get(i).getCorrectAnswer() + "\n");
            }
        }

        System.out.println("===== Quiz Completed =====");
        System.out.println("Your Score: " + score + "/" + quiz.size());

        if (score == quiz.size()) {
            System.out.println("🎉 Excellent! Perfect Score!");
        } else if (score >= quiz.size() / 2) {
            System.out.println("👍 Good Job!");
        } else {
            System.out.println("📚 Keep practicing to improve.");
        }

        sc.close();
    }
}