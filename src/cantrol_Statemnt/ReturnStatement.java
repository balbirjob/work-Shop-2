package cantrol_Statemnt;

public class ReturnStatement {

//return statement=> Ends the execution of a method and returns a value (or nothing, in void methods) to the caller.
    int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        // create object
        ReturnStatement obj = new ReturnStatement();

        // call non-static method using object
        int result = obj.add(6 , 9);

        System.out.println("Sum = " + result);
    }
}
