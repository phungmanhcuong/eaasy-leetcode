class Solution {
    public int maxNonOverlapping(int[] nums, int target) {
        Set<Integer> seen = new HashSet<>(); // prefix sums since the last chosen subarray
        seen.add(0);
        int prefix = 0;
        int count = 0;
        for (int x : nums) {
            prefix += x;
            if (seen.contains(prefix - target)) {
                count++; // a subarray with sum target ends here: take it (it ends as early as possible)
                seen.clear(); // later subarrays must start after this one
                prefix = 0;
            }
            seen.add(prefix);
        }
        return count;
    }
}
