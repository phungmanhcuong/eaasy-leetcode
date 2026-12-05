class Solution {
    public int coinChange(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }
        boolean[] seen = new boolean[amount + 1];
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(0);
        seen[0] = true;
        int used = 0;
        while (!queue.isEmpty()) {
            used++; // every amount reached in this round needs `used` coins
            for (int size = queue.size(); size > 0; size--) {
                int a = queue.poll();
                for (int coin : coins) {
                    if (coin > amount - a) {
                        continue; // would pass the target (written without a + coin, which could overflow)
                    }
                    int next = a + coin;
                    if (next == amount) {
                        return used;
                    }
                    if (!seen[next]) {
                        seen[next] = true;
                        queue.add(next);
                    }
                }
            }
        }
        return -1;
    }
}
