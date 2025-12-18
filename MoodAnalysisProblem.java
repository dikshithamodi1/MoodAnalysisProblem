package MoodAnalysis;

import java.util.Scanner;

public class MoodAnalysisProblem {
    String message;
    public MoodAnalysisProblem() {
        this.message=null;
    }
    public MoodAnalysisProblem(String message) {
        this.message=message;
    }
    public String  analyseMood() {

        message=message.toLowerCase();
        if(message.contains("sad")){
            return "SAD";
        }else if(message.contains("happy")){
            return "HAPPY";
        }
        return "HAPPY";
    }

}
