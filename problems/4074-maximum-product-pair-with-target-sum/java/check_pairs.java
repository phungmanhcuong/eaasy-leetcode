class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        int[] best = {-1, -1};
        long bestProduct = Long.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (i != j && nums[i] + nums[j] == target && nums[i] > nums[j]) {
                    long p = (long) nums[i] * nums[j];
                    if (p > bestProduct) {
                        bestProduct = p;
                        best = new int[] {i, j};
                    }
                }
            }
        }
        return best;
    }
}
