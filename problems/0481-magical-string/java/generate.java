class Solution {
    public int magicalString(int n) {
        if (n <= 3) {
            return 1; // "122" has one 1
        }
        int[] s = new int[n + 2]; // a group of two may overshoot n by one
        s[0] = 1;
        s[1] = 2;
        s[2] = 2;
        int read = 2; // s[read] is the length of the next group to write
        int write = 3;
        int digit = 1; // groups alternate between 1 and 2; "1", "22" are written, so the next is 1
        int ones = 1;
        while (write < n) {
            for (int k = 0; k < s[read] && write < n + 1; k++) {
                s[write] = digit;
                if (digit == 1 && write < n) {
                    ones++;
                }
                write++;
            }
            digit = 3 - digit; // switch between 1 and 2
            read++;
        }
        return ones;
    }
}
