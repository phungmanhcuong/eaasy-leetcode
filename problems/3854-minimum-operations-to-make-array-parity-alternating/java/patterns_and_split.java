class Solution {
    public int[] makeParityAlternating(int[] nums) {
        int n = nums.length;
        int[] wrong = new int[2]; // pattern p: index i should have parity (i + p) % 2
        for (int i = 0; i < n; i++) {
            for (int p = 0; p < 2; p++) {
                if ((nums[i] & 1) != ((i + p) & 1)) {
                    wrong[p]++;
                }
            }
        }
        int ops = Math.min(wrong[0], wrong[1]);
        long bestRange = Long.MAX_VALUE;
        for (int p = 0; p < 2; p++) {
            if (wrong[p] == ops) {
                bestRange = Math.min(bestRange, range(nums, p));
            }
        }
        return new int[] {ops, (int) bestRange};
    }

    /** Smallest max - min when every wrong-parity number moves by exactly 1. */
    private long range(int[] nums, int p) {
        long fixedMin = Long.MAX_VALUE;
        long fixedMax = Long.MIN_VALUE;
        List<Long> move = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if ((nums[i] & 1) != ((i + p) & 1)) {
                move.add((long) nums[i]);
            } else {
                fixedMin = Math.min(fixedMin, nums[i]);
                fixedMax = Math.max(fixedMax, nums[i]);
            }
        }
        Collections.sort(move);
        int m = move.size();
        long best = Long.MAX_VALUE;
        for (int split = 0; split <= m; split++) { // move[0 .. split - 1] go up, the rest go down
            long lo = fixedMin;
            long hi = fixedMax;
            if (split > 0) {
                lo = Math.min(lo, move.get(0) + 1);
                hi = Math.max(hi, move.get(split - 1) + 1);
            }
            if (split < m) {
                lo = Math.min(lo, move.get(split) - 1);
                hi = Math.max(hi, move.get(m - 1) - 1);
            }
            best = Math.min(best, hi - lo);
        }
        return best;
    }
}
