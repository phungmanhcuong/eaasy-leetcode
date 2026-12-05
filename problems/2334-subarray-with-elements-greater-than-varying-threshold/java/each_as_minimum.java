class Solution {
    public int validSubarraySize(int[] nums, int threshold) {
        int n = nums.length;
        int[] left = new int[n]; // the nearest smaller number on the left (or -1)
        int[] right = new int[n]; // the nearest smaller number on the right (or n)
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                right[stack.pop()] = i;
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        while (!stack.isEmpty()) {
            right[stack.pop()] = n;
        }
        for (int i = 0; i < n; i++) {
            int len = right[i] - left[i] - 1; // the widest window where nums[i] is the smallest
            if ((long) nums[i] * len > threshold) {
                return len; // every number in it is > threshold / len
            }
        }
        return -1;
    }
}
