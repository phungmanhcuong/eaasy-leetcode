class Solution {
    public boolean find132pattern(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>(); // candidates for the '3', smallest on top
        long two = Long.MIN_VALUE; // best '2' so far: the largest value that has a larger value to its left
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] < two) {
                return true; // nums[i] is a '1': smaller than a '2' that has a '3' between them
            }
            while (!stack.isEmpty() && stack.peek() < nums[i]) {
                two = stack.pop(); // nums[i] is a '3' for everything smaller to its right
            }
            stack.push(nums[i]);
        }
        return false;
    }
}
