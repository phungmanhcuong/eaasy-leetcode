class Solution {
    public int coinChange(int[] coins, int amount) {
        int unreachable = amount + 1; // more coins than any real answer (which is at most amount)
        int[] fewest = new int[amount + 1]; // fewest[a]: fewest coins that sum to a
        Arrays.fill(fewest, unreachable);
        fewest[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int coin : coins) {
                if (coin <= a) {
                    fewest[a] = Math.min(fewest[a], fewest[a - coin] + 1); // coin is the last coin used
                }
            }
        }
        return fewest[amount] == unreachable ? -1 : fewest[amount];
    }
}
