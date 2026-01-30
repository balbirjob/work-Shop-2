package cantrol_Statemnt;//4.	switch statement => Selects and executes one block of code from many options based on the value of an expression.

public class SwitchStatement {
    public static void main(String[] args) {
        int day = 2;

        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            default: System.out.println("Other day");
        }

    }
}
