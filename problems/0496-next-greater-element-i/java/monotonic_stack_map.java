class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Map<Integer, Integer> next = new HashMap<>(); // value -> the first greater value to its right in nums2
        Deque<Integer> stack = new ArrayDeque<>(); // values still waiting for a greater one; decreasing
        for (int x : nums2) {
            while (!stack.isEmpty() && stack.peek() < x) {
                next.put(stack.pop(), x); // x is the next greater element of everything smaller on the stack
            }
            stack.push(x);
        }
        int[] res = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            res[i] = next.getOrDefault(nums1[i], -1); // still on the stack at the end: nothing greater
        }
        return res;
    }
}
