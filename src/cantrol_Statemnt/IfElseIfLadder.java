package cantrol_Statemnt;//3.	if-else-if ladder => Used to test multiple conditions one by one, executing the block of the first true condition

public class IfElseIfLadder {
    public static void main(String[] args) {
        int marks = 75;

        if (marks >= 80) {
            System.out.println("Grade A");
        } else if (marks >= 60) {
            System.out.println("Grade B");
        } else if (marks >= 40) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }

    }
}
