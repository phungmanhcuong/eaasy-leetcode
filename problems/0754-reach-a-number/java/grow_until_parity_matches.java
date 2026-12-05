class Solution {
    public int reachNumber(int target) {
        long t = Math.abs((long) target); // the problem is symmetric
        long sum = 0;
        int k = 0;
        while (sum < t || (sum - t) % 2 != 0) {
            k++;
            sum += k;
        }
        return k;
    }
}
