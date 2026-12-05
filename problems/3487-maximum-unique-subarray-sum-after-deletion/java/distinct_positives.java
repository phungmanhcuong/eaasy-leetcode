class Solution {
    public int maxSum(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int sum = 0;
        int largest = Integer.MIN_VALUE;
        for (int x : nums) {
            largest = Math.max(largest, x);
            if (x > 0 && seen.add(x)) {
                sum += x; // each positive value once
            }
        }
        return largest <= 0 ? largest : sum; // nothing positive: one number, the largest
    }
}
