class Solution {
    public int maxJump(int[] stones) {
        int best = stones[1] - stones[0]; // with two stones the frog jumps straight there and back
        for (int i = 2; i < stones.length; i++) {
            best = Math.max(best, stones[i] - stones[i - 2]); // jumps skip exactly one stone
        }
        return best;
    }
}
