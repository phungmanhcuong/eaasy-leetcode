class Solution {
    public int countKDifference(int[] nums, int k) {
        int[] seen = new int[201]; // values are at most 100; extra room for x + k
        int pairs = 0;
        for (int x : nums) {
            if (x - k >= 1) {
                pairs += seen[x - k];
            }
            pairs += seen[x + k];
            seen[x]++;
        }
        return pairs;
    }
}
