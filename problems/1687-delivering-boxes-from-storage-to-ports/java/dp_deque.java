class Solution {
    public int boxDelivering(int[][] boxes, int portsCount, int maxBoxes, int maxWeight) {
        int n = boxes.length;
        int[] changes = new int[n + 1]; // changes[i]: port changes between boxes 1..i (1-based)
        long[] weight = new long[n + 1]; // total weight of boxes 1..i
        for (int i = 1; i <= n; i++) {
            weight[i] = weight[i - 1] + boxes[i - 1][1];
            changes[i] = changes[i - 1] + (i > 1 && boxes[i - 1][0] != boxes[i - 2][0] ? 1 : 0);
        }
        int[] dp = new int[n + 1]; // dp[i]: fewest trips to deliver boxes 1..i
        Deque<Integer> deque = new ArrayDeque<>(); // candidate j, with dp[j] - changes[j + 1] increasing
        deque.add(0);
        for (int i = 1; i <= n; i++) {
            // drop starts that break the box or weight limit for a load of boxes j+1..i
            while (i - deque.peekFirst() > maxBoxes || weight[i] - weight[deque.peekFirst()] > maxWeight) {
                deque.pollFirst();
            }
            int j = deque.peekFirst();
            // a load j+1..i: go out, visit each port change, come back
            dp[i] = dp[j] - changes[j + 1] + changes[i] + 2;
            if (i < n) {
                int key = dp[i] - changes[i + 1];
                while (!deque.isEmpty() && dp[deque.peekLast()] - changes[deque.peekLast() + 1] >= key) {
                    deque.pollLast(); // never better than i from now on
                }
                deque.addLast(i);
            }
        }
        return dp[n];
    }
}
