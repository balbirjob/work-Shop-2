package cantrol_Statemnt;

public class BreakStatement {

// Break statement =>Immediately terminates the nearest loop or  transfers control to the next statement after it.
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;     // loop stops when i is 5
            }
            System.out.println(i); // next statement
        }



    }
}
