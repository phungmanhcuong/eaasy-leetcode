class Solution {
    public List<Integer> findCoins(int[] numWays) {
        int n = numWays.length;
        long[] ways = new long[n + 1]; // ways[a]: ways to make a with the coins found so far
        ways[0] = 1;
        List<Integer> coins = new ArrayList<>();
        for (int a = 1; a <= n; a++) {
            long want = numWays[a - 1];
            if (want == ways[a] + 1) { // one extra way: a itself must be a coin
                coins.add(a);
                for (int x = a; x <= n; x++) {
                    ways[x] += ways[x - a]; // add the coin to the counts
                }
            } else if (want != ways[a]) {
                return new ArrayList<>(); // no coin set gives these counts
            }
        }
        return coins;
    }
}
