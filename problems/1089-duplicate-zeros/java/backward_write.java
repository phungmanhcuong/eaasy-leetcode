class Solution {
    public void duplicateZeros(int[] arr) {
        int n = arr.length;
        int zeros = 0;
        for (int x : arr) {
            if (x == 0) {
                zeros++;
            }
        }
        // element i moves to i + (zeros before it); go backwards so nothing is overwritten before it is read
        int write = n + zeros - 1; // position in the imaginary, fully expanded array
        for (int read = n - 1; read >= 0; read--) {
            if (write < n) {
                arr[write] = arr[read];
            }
            write--;
            if (arr[read] == 0) {
                if (write < n) {
                    arr[write] = 0; // the duplicate
                }
                write--;
            }
        }
    }
}
