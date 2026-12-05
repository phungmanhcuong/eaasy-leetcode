class Solution {
    public boolean isPowerOfThree(int n) {
        // 3^19 = 1162261467 is the largest power of 3 below 2^31; its only divisors are powers of 3
        return n > 0 && 1162261467 % n == 0;
    }
}
