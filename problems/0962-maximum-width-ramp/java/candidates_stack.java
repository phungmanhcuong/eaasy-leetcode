class Solution {
    public int maxWidthRamp(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>(); // indices whose values are strictly decreasing: prefix minima
        for (int i = 0; i < nums.length; i++) {
            if (stack.isEmpty() || nums[i] < nums[stack.peek()]) {
                stack.push(i); // a later index with a larger or equal value is never a better left end
            }
        }
        int best = 0;
        for (int j = nums.length - 1; j >= 0; j--) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[j]) {
                best = Math.max(best, j - stack.pop()); // j is the farthest right end for this candidate
            }
        }
        return best;
    }
}
