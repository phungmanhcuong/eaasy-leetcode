class Solution {
    public int clumsy(int n) {
        if (n <= 2) {
            return n;
        }
        if (n == 3) {
            return 6; // 3 * 2 / 1
        }
        if (n == 4) {
            return 7; // 4 * 3 / 2 + 1
        }
        switch (n % 4) {
            case 0:
                return n + 1;
            case 3:
                return n - 1;
            default:
                return n + 2; // remainders 1 and 2
        }
    }
}
