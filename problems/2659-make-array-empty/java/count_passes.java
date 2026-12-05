class Solution {
    public long countOperationsToEmptyArray(int[] nums) {
        int n = nums.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(nums[a], nums[b])); // the removal order
        long ops = n; // every number is removed once
        for (int i = 1; i < n; i++) {
            if (order[i] < order[i - 1]) {
                ops += n - i; // wrap around: every number still left moves to the back once
            }
        }
        return ops;
    }
}
