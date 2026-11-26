/**
 * Activity 31 - Use an if statement to find the first entry in the
 * array and replace it with "fourth".
 */
public class Activity31 {
    public static void main(String[] args) {
        String[][] arr = {{"first", "second"}, {"third", "fourth"}, {"fifth", "sixth"}};
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 2; col++) {
                if (row == 0 && col == 0) {
                    arr[row][col] = "fourth";
                }
                System.out.println(arr[row][col]);
            }
        }
    }
}
