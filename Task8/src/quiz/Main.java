package quiz;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

class Question {
	private String text;
	private List<String> options;
	private int correctOption;

	public Question(String text, List<String> options, int correctOption) {
		this.text = text;
		this.options = options;
		this.correctOption = correctOption;
	}

	public void display() {
		System.out.println(text);
		for (int i = 0; i < options.size(); i++) {
			System.out.println((i + 1) + ". " + options.get(i));
		}
	}

	public boolean isCorrect(int userAnswer) {
		return userAnswer == correctOption;
	}

	public String getCorrectAnswerText() {
		return options.get(correctOption - 1);
	}

	public int getOptionCount() {
		return options.size();
	}
}

class Quiz {
	private List<Question> questions = new ArrayList<>();
	private int score = 0;

	public void addQuestion(Question q) {
		questions.add(q);
	}

	public void start() {
		Scanner sc = new Scanner(System.in);

		for (Question q : questions) {
			q.display();
			System.out.print("Your answer (1." + q.getOptionCount() + "): ");
			int ans = sc.nextInt();

			if (q.isCorrect(ans)) {
				System.out.println("Correct!\n");
				score++;
			} else {
				System.out.println("Wrong! Correct answer: " + q.getCorrectAnswerText() + "\n");
			}
		}

		System.out.println("Quiz Over.Your Score: " + score + "/" + questions.size());
		sc.close();
	}
}

public class Main {
	public static void main(String[] args) {
		Quiz quiz = new Quiz();

		quiz.addQuestion(new Question("Which of the following is not an OOPS concept in Java?",
				Arrays.asList("Polymorphism", "Inheritance", "Compilation", "Encapsulation"), 3));

		quiz.addQuestion(new Question("Which component is used to compile, debug and execute the java programs?",
				Arrays.asList("JRE", "JIT", "JDK", "JVM"), 3));

		quiz.addQuestion(new Question("Which of these are selection statements in Java?",
				Arrays.asList("break", "continue", "for()", "if()"), 4));

		quiz.start();
	}
}
