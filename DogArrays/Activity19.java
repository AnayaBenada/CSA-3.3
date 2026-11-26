/**
 * 3.3 Activity 19
 * The starting program: two arrays are DECLARED but NOT initialized.
 *
 * Q: If you were to print out either array, what would the results be?
 * A: The program will not compile. myDogs and neighborsDogs are local
 *    variables that were never given a value, so Java gives the error
 *    "variable myDogs might not have been initialized".
 *    (Uncomment the println below to see the error.)
 */
public class Activity19 {
    public static void main(String[] args) {
        Dog[] myDogs;
        Dog[] neighborsDogs;

        // System.out.println(myDogs);
        // System.out.println(neighborsDogs);
        System.out.println("Arrays declared but not initialized.");
    }
}
