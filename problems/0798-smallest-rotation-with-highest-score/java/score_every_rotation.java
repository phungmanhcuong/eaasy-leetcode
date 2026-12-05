class Solution {
    public int bestRotation(int[] nums) {
        int n = nums.length;
        int best = 0;
        int bestScore = -1;
        for (int k = 0; k < n; k++) {
            int score = 0;
            for (int j = 0; j < n; j++) {
                if (nums[(j + k) % n] <= j) { // after rotating by k, index j holds nums[(j + k) % n]
                    score++;
                }
            }
            if (score > bestScore) {
                bestScore = score;
                best = k;
            }
        }
        return best;
    }
}
