class Solution {
    public int countDigitOne(int n) {
        long count = 0;
        for (long place = 1; place <= n; place *= 10) { // 1, 10, 100, ...
            long higher = n / (place * 10); // the digits to the left of this place
            long digit = n / place % 10; // the digit at this place
            long lower = n % place; // the digits to the right
            if (digit == 0) {
                count += higher * place; // only complete blocks
            } else if (digit == 1) {
                count += higher * place + lower + 1; // complete blocks, plus the started one
            } else {
                count += (higher + 1) * place; // the current block is complete too
            }
        }
        return (int) count;
    }
}
