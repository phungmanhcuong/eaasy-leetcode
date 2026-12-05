class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n + 1]; // prefix[i]: sum of nums[0..i)
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        for (int i = 0; i < n; i++) {
            if (prefix[i] == prefix[n] - prefix[i + 1]) { // before i == after i
                return i;
            }
        }
        return -1;
    }
}
