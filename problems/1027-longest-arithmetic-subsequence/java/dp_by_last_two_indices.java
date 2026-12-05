class Solution {
    public int longestArithSeqLength(int[] nums) {
        int n = nums.length;
        int best = 2;
        int[][] length = new int[n][n]; // length[j][k]: longest progression whose last two elements are at j < k
        int[] lastIndex = new int[1001]; // latest index before j holding each value, or -1
        Arrays.fill(lastIndex, -1);
        for (int j = 0; j < n; j++) {
            for (int k = j + 1; k < n; k++) {
                length[j][k] = 2;
                int before = 2 * nums[j] - nums[k]; // the value that must precede nums[j]
                if (before >= 0 && before <= 500 && lastIndex[before] >= 0) {
                    length[j][k] = length[lastIndex[before]][j] + 1;
                }
                best = Math.max(best, length[j][k]);
            }
            lastIndex[nums[j]] = j; // now available as a predecessor of later middles
        }
        return best;
    }
}
