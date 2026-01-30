package cantrol_Statemnt;

public class ContinueStatement {
//    continue statement => Skips the remaining statements of the current loop iteration and jumps to the next iteration.


    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;  // skip printing 3
            }
            System.out.println(i);
        }


    }

}
