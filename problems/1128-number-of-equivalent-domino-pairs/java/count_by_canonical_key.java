class Solution {
    public int numEquivDominoPairs(int[][] dominoes) {
        int[] seen = new int[100]; // key: smaller value * 10 + larger value
        int pairs = 0;
        for (int[] d : dominoes) {
            int key = Math.min(d[0], d[1]) * 10 + Math.max(d[0], d[1]);
            pairs += seen[key]; // one pair with each equivalent domino seen before
            seen[key]++;
        }
        return pairs;
    }
}
