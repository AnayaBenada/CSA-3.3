/**
 * Activity 29 - Introduce a bug: inner loop literal changed from 2 to 3.
 * Prediction: each row only has 2 elements (indexes 0 and 1), so when
 * col reaches 2 the program crashes with
 * ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2.
 * The first row's 2 values print before the crash.
 */
public class Activity29 {
    public static void main(String[] args) {
        String[][] arr = {{"first", "second"}, {"third", "fourth"}, {"fifth", "sixth"}};
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) { // BUG: was 2
                System.out.println(arr[row][col]);
            }
        }
    }
}
