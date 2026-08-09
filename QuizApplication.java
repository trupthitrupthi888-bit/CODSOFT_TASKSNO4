import java.util.Scanner;
public class QuizApplication {

    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int score = 0;
     String[] questions = {
    "What is the capital of India?",
    "Which language is platform independent?",
    "Who invented Java?"
};
String[][] options = {
    {"A. Delhi","B. Mumbai","C. Chennai","D. Kolkata"},
    {"A. Python","B. Java","C. C++","D. HTML"},
    {"A. James Gosling","B. Dennis Ritchie","C. Bjarne Stroustrup","D. Guido van Rossum"}
};
char[] answers = {'A','B','A'};
for(int i=0;i<questions.length;i++){

    System.out.println();
    System.out.println(questions[i]);

    for(int j=0;j<options[i].length;j++){
        System.out.println(options[i][j]);
    }

    System.out.print("Enter Answer: ");
    char userAnswer=sc.next().toUpperCase().charAt(0);

    if(userAnswer==answers[i]){
        System.out.println("Correct!");
        score++;
    }else{
        System.out.println("Wrong!");
    }
}
System.out.println();
System.out.println("Quiz Completed");
System.out.println("Your Score = " + score + "/" + questions.length);

sc.close();
    }
}