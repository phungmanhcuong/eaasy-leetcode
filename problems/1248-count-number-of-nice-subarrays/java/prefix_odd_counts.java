class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int[] seen = new int[nums.length + 1]; // seen[c]: prefixes with exactly c odd numbers
        seen[0] = 1;
        int odd = 0;
        int count = 0;
        for (int x : nums) {
            odd += x & 1;
            if (odd >= k) {
                count += seen[odd - k]; // each such earlier prefix starts a subarray with exactly k odds
            }
            seen[odd]++;
        }
        return count;
    }
}
