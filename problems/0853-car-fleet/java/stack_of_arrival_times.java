class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> position[a] - position[b]); // farthest from the target first
        Deque<Double> stack = new ArrayDeque<>(); // arrival times of the fleets so far; decreasing towards the top
        for (int i : order) {
            double time = (double) (target - position[i]) / speed[i];
            while (!stack.isEmpty() && stack.peek() <= time) {
                stack.pop(); // the cars behind would arrive sooner: they are held up by this car
            }
            stack.push(time);
        }
        return stack.size();
    }
}
