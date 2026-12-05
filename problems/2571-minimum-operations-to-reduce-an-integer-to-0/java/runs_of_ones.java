class Solution {
    public int minOperations(int n) {
        int ops = 0;
        while (n > 0) {
            if ((n & 3) == 3) { // two or more 1s at the bottom: add 1 to make them carry
                n += 1;
                ops++;
            } else if ((n & 1) == 1) { // a lone 1: subtract it
                n -= 1;
                ops++;
            } else {
                n >>= 1; // zeros cost nothing
            }
        }
        return ops;
    }
}
