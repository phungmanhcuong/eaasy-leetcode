class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, -1);
        Deque<Integer> stack = new ArrayDeque<>(); // indices still waiting for a greater value
        for (int k = 0; k < 2 * n; k++) { // the second lap lets late elements look at the beginning
            int i = k % n;
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                res[stack.pop()] = nums[i];
            }
            if (k < n) {
                stack.push(i); // each index is pushed once; in the second lap we only resolve
            }
        }
        return res;
    }
}
