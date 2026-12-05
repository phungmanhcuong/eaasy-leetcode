class Solution {
    public boolean containsPattern(int[] arr, int m, int k) {
        int run = 0; // positions in a row that equal the value m steps earlier
        for (int i = m; i < arr.length; i++) {
            run = arr[i] == arr[i - m] ? run + 1 : 0;
            if (run == (k - 1) * m) {
                return true; // the block before them, plus k - 1 exact copies
            }
        }
        return false;
    }
}
