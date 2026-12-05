class Solution {
    public int minOperations(int[] nums) {
        int[] stack = new int[nums.length + 1];
        int top = 0;
        int ops = 0;
        for (int x : nums) {
            while (top > 0 && stack[top - 1] > x) {
                top--; // x stands in the way: bigger values before it are finished
            }
            if (x > 0 && (top == 0 || stack[top - 1] < x)) {
                stack[top++] = x; // a new value: one more operation
                ops++;
            }
        }
        return ops;
    }
}
