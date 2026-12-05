class Solution {
    public int minIncrementForUnique(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int moves = 0;
        int next = 0; // smallest value the current element may take
        for (int x : a) {
            int value = Math.max(x, next);
            moves += value - x;
            next = value + 1;
        }
        return moves;
    }
}
