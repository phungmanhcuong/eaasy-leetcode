class Solution {
    public int trailingZeroes(int n) {
        int count = 0;
        while (n > 0) {
            n /= 5; // multiples of 5, then of 25, then of 125, ...
            count += n;
        }
        return count;
    }
}
