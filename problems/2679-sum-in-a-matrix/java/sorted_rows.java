class Solution {
    public int matrixSum(int[][] nums) {
        int[][] rows = new int[nums.length][];
        for (int r = 0; r < nums.length; r++) {
            rows[r] = nums[r].clone();
            Arrays.sort(rows[r]); // round k takes the k-th largest of each row
        }
        int score = 0;
        for (int c = 0; c < rows[0].length; c++) {
            int best = 0;
            for (int[] row : rows) {
                best = Math.max(best, row[c]);
            }
            score += best; // the biggest number removed in this round
        }
        return score;
    }
}
