class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> seen = new HashMap<>(); // prefix sum -> number of earlier prefixes with that sum
        seen.put(0, 1); // the empty prefix
        int prefix = 0;
        int count = 0;
        for (int x : nums) {
            prefix += x;
            // a subarray ending here sums to k exactly when it starts after a prefix with sum prefix - k
            count += seen.getOrDefault(prefix - k, 0);
            seen.merge(prefix, 1, Integer::sum);
        }
        return count;
    }
}
