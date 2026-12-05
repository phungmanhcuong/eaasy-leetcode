class Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        int n = nums.length;
        int[] stack = new int[k];
        int size = 0;
        for (int i = 0; i < n; i++) {
            // a smaller number replaces bigger ones in front, if enough numbers remain to fill k places
            while (size > 0 && stack[size - 1] > nums[i] && size - 1 + (n - i) >= k) {
                size--;
            }
            if (size < k) {
                stack[size++] = nums[i];
            }
        }
        return stack;
    }
}
