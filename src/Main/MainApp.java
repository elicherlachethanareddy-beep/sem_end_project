package Main;
	import java.util.*;

import Quizevaluator.QuizEvaluator;

	public class MainApp {
	    public static void main(String[] args) throws Exception {

	        Scanner sc = new Scanner(System.in);

	        String qPath = "questions.csv";
	        String rPath = "responses.csv";
	        String report = "report.csv";

	        System.out.println("===== QUIZ EVALUATION SYSTEM =====");
	        System.out.println("Choose scoring: 1) Normal  2) Negative (0.25)");
	        String choice = sc.nextLine();

	        boolean negative = choice.equals("2");

	        QuizEvaluator evaluator = new QuizEvaluator(
	                "questions.csv",
	                "responses.csv",
	                "exportresults.csv",
	                true
	        );

	        while (true) {
	            System.out.println("\n1. Load Questions\n2. Load Responses\n3. Evaluate\n4. Export Report\n5. Exit");
	            String op = sc.nextLine();

	            switch (op) {
	                case "1": 
	                	evaluator.loadQuestions();
	                    break;
	                case "2": 
	                	evaluator.loadResponses();
	                    break;
	                case "3": 
	                	evaluator.evaluateAll(); 
	                	break;
	                case "4": 
	                	evaluator.exportResults(); 
	                	break;
	               	default: 
	               		System.out.println("Invalid option");
	            }
	        }
	    }
	}


