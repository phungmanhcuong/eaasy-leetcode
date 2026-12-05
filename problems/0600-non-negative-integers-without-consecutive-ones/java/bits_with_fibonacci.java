class Solution {
    public int findIntegers(int n) {
        int[] fib = new int[32]; // fib[k]: binary strings of length k without two consecutive ones
        fib[0] = 1;
        fib[1] = 2;
        for (int k = 2; k < 32; k++) {
            fib[k] = fib[k - 1] + fib[k - 2];
        }
        int count = 0;
        boolean prevOne = false; // was the previous (higher) bit of n a 1?
        for (int bit = 30; bit >= 0; bit--) {
            if ((n >> bit & 1) == 1) {
                // put a 0 here instead: the number is then smaller than n whatever follows
                count += fib[bit];
                if (prevOne) {
                    return count; // n itself has "11": no number sharing this prefix is valid
                }
                prevOne = true;
            } else {
                prevOne = false;
            }
        }
        return count + 1; // n itself is valid
    }
}
