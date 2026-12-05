class Solution {
    public boolean partitionArray(int[] nums, int k) {
        int n = nums.length;
        if (n % k != 0) {
            return false;
        }
        int groups = n / k;
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            if (count.merge(x, 1, Integer::sum) > groups) {
                return false; // more copies than groups
            }
        }
        return true;
    }
}
