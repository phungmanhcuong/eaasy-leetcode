class Solution {
    public int minMoves(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        long moves = 0;
        for (int i = sorted.length - 1; i > 0; i--) {
            moves += (long) sorted[i] - sorted[0]; // this element must come down to the smallest one
        }
        return (int) moves;
    }
}
