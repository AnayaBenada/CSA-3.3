/**
 * Activity 32 - Column-major traversal using length instead of literals.
 * Outer loop = columns (arr[0].length), inner loop = rows (arr.length).
 *
 * How many times will you iterate over arr[5][2]?  5 x 2 = 10
 * Over arr[10][20]?                                10 x 20 = 200
 */
public class Activity32 {
    public static void main(String[] args) {
        String[][] arr = {{"first", "second"}, {"third", "fourth"}, {"fifth", "sixth"}};
        for (int col = 0; col < arr[0].length; col++) {
            for (int row = 0; row < arr.length; row++) {
                System.out.println(arr[row][col]);
            }
        }
    }
}
