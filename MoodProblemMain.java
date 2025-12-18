package MoodAnalysis;

import java.util.Scanner;

public class MoodProblemMain {
    public static void main(String[] args) {
        MoodAnalysisProblem mdp = new MoodAnalysisProblem();
        Scanner sc = new Scanner(System.in);
        String input=sc.nextLine();
        MoodAnalysisProblem mdp1 = new MoodAnalysisProblem();
        MoodAnalysisProblem mdp2 = new MoodAnalysisProblem(input);
        System.out.println(mdp1.analyseMood());//default constructor
        System.out.println(mdp2.analyseMood());//parameterized constructor
    }
}
