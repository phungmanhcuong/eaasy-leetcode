class Solution {
    public int totalSteps(int[] nums) {
        Deque<int[]> stack = new ArrayDeque<>(); // {value, step at which it is removed (0 = never)}
        int answer = 0;
        for (int x : nums) {
            int steps = 0;
            while (!stack.isEmpty() && stack.peek()[0] <= x) {
                steps = Math.max(steps, stack.pop()[1]); // x can only go after these are gone
            }
            steps = stack.isEmpty() ? 0 : steps + 1; // nothing bigger on the left: x stays forever
            answer = Math.max(answer, steps);
            stack.push(new int[] {x, steps});
        }
        return answer;
    }
}
