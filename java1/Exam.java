
public class Exam {

    public static void main(String[] args) {

        final int maxMarks = 10;

        String name = "Ragavi";

        // Multiple Choice Question
        String mcqQuestion = "What is the capital of India?";
        String mcqAnswer = "Delhi";
        String correctAnswer = "Delhi";

        System.out.println("Multiple Choice Question");
        System.out.println("Student Name: " + name);
        System.out.println("Question: " + mcqQuestion);
        System.out.println("Your Answer: " + mcqAnswer);

        if (mcqAnswer.equals(correctAnswer)) {
            System.out.println("Marks: " + maxMarks);
        } else {
            System.out.println("Marks: 0");
        }

        System.out.println();

        // Descriptive Question
        String descQuestion = "Explain Java?";
        int obtainedMarks = 8;

        System.out.println("Descriptive Question");
        System.out.println("Student Name: " + name);
        System.out.println("Question: " + descQuestion);
        System.out.println("Maximum Marks: " + maxMarks);
        System.out.println("Obtained Marks: " + obtainedMarks);
    }
}

