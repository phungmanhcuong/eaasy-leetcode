class Solution {
    public boolean stoneGameIX(int[] stones) {
        int[] c = new int[3]; // how many stones have each remainder mod 3
        for (int s : stones) {
            c[s % 3]++;
        }
        if (c[0] % 2 == 0) {
            // multiples of 3 cancel out in pairs; Alice starts with the rarer kind and can force Bob to hit 0 mod 3
            return c[1] >= 1 && c[2] >= 1;
        }
        // one spare multiple of 3 swaps the turns once: Alice needs a big imbalance
        return Math.abs(c[1] - c[2]) > 2;
    }
}
