class Solution {
    public long sumDigitDifferences(int[] nums) {
        long n = nums.length;
        long total = 0;
        int[] v = nums.clone();
        while (v[0] > 0) { // one digit position at a time (all numbers have the same length)
            long[] count = new long[10];
            for (int i = 0; i < v.length; i++) {
                count[v[i] % 10]++;
                v[i] /= 10;
            }
            long same = 0;
            for (long c : count) {
                same += c * (c - 1) / 2; // pairs with the same digit here
            }
            total += n * (n - 1) / 2 - same;
        }
        return total;
    }
}
