class Solution {
    public int maxTotalReward(int[] rewardValues) {
        int[] v = rewardValues.clone();
        Arrays.sort(v);
        int top = v[v.length - 1];
        boolean[] can = new boolean[2 * top]; // can[t]: some choice adds up to exactly t
        can[0] = true;
        for (int i = 0; i < v.length; i++) {
            if (i > 0 && v[i] == v[i - 1]) {
                continue; // a repeated value can never be taken twice
            }
            for (int t = v[i] - 1; t >= 0; t--) { // only totals below v[i] may take it
                if (can[t]) {
                    can[t + v[i]] = true;
                }
            }
        }
        for (int t = can.length - 1; ; t--) {
            if (can[t]) {
                return t;
            }
        }
    }
}
