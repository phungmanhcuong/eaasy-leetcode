class Solution {
    public int maximumGap(int[] nums) {
        int n = nums.length;
        if (n < 2) {
            return 0;
        }
        int lo = Integer.MAX_VALUE;
        int hi = Integer.MIN_VALUE;
        for (int x : nums) {
            lo = Math.min(lo, x);
            hi = Math.max(hi, x);
        }
        if (lo == hi) {
            return 0;
        }
        // the largest gap is at least ceil((hi - lo) / (n - 1)); with buckets of that width
        // the two values of the largest gap can never share a bucket
        int width = Math.max(1, (hi - lo + n - 2) / (n - 1));
        int count = (hi - lo) / width + 1;
        int[] bucketMin = new int[count];
        int[] bucketMax = new int[count];
        Arrays.fill(bucketMin, Integer.MAX_VALUE);
        Arrays.fill(bucketMax, Integer.MIN_VALUE);
        for (int x : nums) {
            int b = (x - lo) / width;
            bucketMin[b] = Math.min(bucketMin[b], x);
            bucketMax[b] = Math.max(bucketMax[b], x);
        }
        int best = 0;
        int prevMax = lo; // largest value of the last non-empty bucket
        for (int b = 0; b < count; b++) {
            if (bucketMin[b] == Integer.MAX_VALUE) {
                continue; // empty bucket
            }
            best = Math.max(best, bucketMin[b] - prevMax);
            prevMax = bucketMax[b];
        }
        return best;
    }
}
