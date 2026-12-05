class Solution {
    public long makeIntegerBeautiful(long n, int target) {
        long x = 0;
        long base = 1;
        while (digitSum(n + x) > target) {
            base *= 10;
            x = (base - n % base) % base; // round n up to the next multiple of base
        }
        return x;
    }

    private long digitSum(long v) {
        long s = 0;
        for (; v > 0; v /= 10) {
            s += v % 10;
        }
        return s;
    }
}
