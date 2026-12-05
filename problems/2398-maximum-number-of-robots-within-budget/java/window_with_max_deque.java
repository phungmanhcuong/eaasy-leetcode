class Solution {
    public int maximumRobots(int[] chargeTimes, int[] runningCosts, long budget) {
        Deque<Integer> maxQ = new ArrayDeque<>(); // indexes with decreasing charge times
        long sum = 0;
        int left = 0;
        int best = 0;
        for (int right = 0; right < chargeTimes.length; right++) {
            while (!maxQ.isEmpty() && chargeTimes[maxQ.peekLast()] <= chargeTimes[right]) {
                maxQ.pollLast(); // smaller charge times can never be the window's max again
            }
            maxQ.addLast(right);
            sum += runningCosts[right];
            while (!maxQ.isEmpty() && (long) chargeTimes[maxQ.peekFirst()] + (long) (right - left + 1) * sum > budget) {
                sum -= runningCosts[left];
                if (maxQ.peekFirst() == left) {
                    maxQ.pollFirst();
                }
                left++; // too expensive: drop the leftmost robot
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
