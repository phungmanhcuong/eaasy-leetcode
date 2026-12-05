class Solution {
    public int change(int amount, int[] coins) {
        int[] ways = new int[amount + 1]; // ways[a]: combinations of the coins seen so far that sum to a
        ways[0] = 1;
        for (int coin : coins) { // coins outside: a combination is built in one fixed order of coin types
            for (int a = coin; a <= amount; a++) { // upwards: the same coin may be used again
                ways[a] += ways[a - coin];
            }
        }
        return ways[amount];
    }
}
