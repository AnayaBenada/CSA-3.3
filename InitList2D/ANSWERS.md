# CSA 3.3 – InitList2D

**29 – Response:** Changing the inner loop from 2 to 3 makes it try to read index 2 of each row, but each row only has indexes 0 and 1. The first row's values print, then the program crashes with `ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2`.

**31 – Screenshot:** see `screenshots/activity31.png` (an `if (row == 0 && col == 0)` replaces "first" with "fourth").

**32 – Screenshot:** see `screenshots/activity32.png` (outer loop `col < arr[0].length`, inner loop `row < arr.length`).

**How many iterations?** `arr[5][2]` → 5 × 2 = **10**. `arr[10][20]` → 10 × 20 = **200**.

**Conclusion Question 1:** A 2D array in Java is an array of 1D arrays. The outer array holds the rows: each element of the outer array is itself a 1D array representing one row. The inner arrays hold the values in that row, so the index into an inner array is the column. `arr.length` gives the number of rows (length of the outer array), and `arr[0].length` gives the number of columns (length of an inner array). `arr[r][c]` means: go to row `r` in the outer array, then column `c` in that inner array.
