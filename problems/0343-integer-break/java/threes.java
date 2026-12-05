class Solution {
    public int integerBreak(int n) {
        if (n <= 3) {
            return n - 1; // at least two parts are required: 2 = 1 + 1, 3 = 1 + 2
        }
        int threes = n / 3;
        int rest = n % 3;
        if (rest == 1) {
            threes--; // 3 + 1 is worse than 2 + 2
            rest = 4;
        } else if (rest == 0) {
            rest = 1;
        }
        int product = rest;
        for (int i = 0; i < threes; i++) {
            product *= 3;
        }
        return product;
    }
}
