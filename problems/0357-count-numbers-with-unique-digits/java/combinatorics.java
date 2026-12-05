class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        int total = 1; // the number 0
        int withLength = 9; // numbers with exactly 1 digit and no leading zero: 1..9
        int choices = 9; // choices for the next digit: 10 digits minus those already used
        for (int len = 1; len <= n && len <= 10; len++) {
            total += withLength;
            withLength *= choices--; // append one more digit that differs from all before it
        }
        return total;
    }
}
