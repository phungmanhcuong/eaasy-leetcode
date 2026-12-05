class Solution {
    public int lastStoneWeightII(int[] stones) {
        int total = 0;
        for (int s : stones) {
            total += s;
        }
        int half = total / 2;
        boolean[] reachable = new boolean[half + 1]; // reachable[x]: some subset of the stones sums to x
        reachable[0] = true;
        for (int s : stones) {
            for (int x = half; x >= s; x--) { // downwards: each stone is used at most once
                reachable[x] = reachable[x] || reachable[x - s];
            }
        }
        for (int x = half; x >= 0; x--) {
            if (reachable[x]) {
                return total - 2 * x; // groups of weight x and total - x
            }
        }
        return total; // not reached: x = 0 is always reachable
    }
}
