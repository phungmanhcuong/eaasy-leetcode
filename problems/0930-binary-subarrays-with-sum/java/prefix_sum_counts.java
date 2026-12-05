class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int[] seen = new int[nums.length + 1]; // seen[s]: how many prefixes so far have sum s
        seen[0] = 1; // the empty prefix
        int prefix = 0;
        int count = 0;
        for (int x : nums) {
            prefix += x;
            if (prefix >= goal) {
                count += seen[prefix - goal]; // every earlier prefix with that sum starts a valid subarray
            }
            seen[prefix]++;
        }
        return count;
    }
}
