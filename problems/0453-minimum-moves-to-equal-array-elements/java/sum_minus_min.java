class Solution {
    public int minMoves(int[] nums) {
        long sum = 0;
        int min = Integer.MAX_VALUE;
        for (int x : nums) {
            sum += x;
            min = Math.min(min, x);
        }
        // each move lowers one element by 1 relative to the others: bring everything down to the minimum
        return (int) (sum - (long) min * nums.length);
    }
}
