/**
 * 3.3 Activity 23
 * Prediction: this will NOT compile. A Dog[] array can only hold Dog
 * objects, and new String("Tramp") is a String.
 * Error: incompatible types: String cannot be converted to Dog
 * (Uncomment the two lines below to see the error.)
 */
public class Activity23 {
    public static void main(String[] args) {
        // Dog[] friendsDogs = {new Dog("Lady"), new String("Tramp")};
        // System.out.println(friendsDogs[0] + " and " + friendsDogs[1]);
        System.out.println("See comment: String cannot be converted to Dog.");
    }
}
