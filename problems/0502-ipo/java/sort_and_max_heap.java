class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        Integer[] order = new Integer[n]; // project indices by increasing required capital
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(capital[a], capital[b]));
        PriorityQueue<Integer> affordable = new PriorityQueue<>(Collections.reverseOrder()); // profits, largest on top
        int next = 0; // first project (in sorted order) that is not affordable yet
        for (int round = 0; round < k; round++) {
            while (next < n && capital[order[next]] <= w) {
                affordable.add(profits[order[next++]]); // unlocked by the current capital
            }
            if (affordable.isEmpty()) {
                break; // nothing can be started, now or later
            }
            w += affordable.poll(); // do the most profitable project that is within reach
        }
        return w;
    }
}
