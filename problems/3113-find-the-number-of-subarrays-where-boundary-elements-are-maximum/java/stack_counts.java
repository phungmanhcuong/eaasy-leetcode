class Solution {
    public long numberOfSubarrays(int[] nums) {
        Deque<int[]> stack = new ArrayDeque<>(); // {value, copies seen since a bigger value}
        long total = 0;
        for (int x : nums) {
            while (!stack.isEmpty() && stack.peek()[0] < x) {
                stack.pop(); // a smaller value can never be the max again
            }
            if (!stack.isEmpty() && stack.peek()[0] == x) {
                stack.peek()[1]++;
            } else {
                stack.push(new int[] {x, 1});
            }
            total += stack.peek()[1]; // pair x with each copy (itself included)
        }
        return total;
    }
}
