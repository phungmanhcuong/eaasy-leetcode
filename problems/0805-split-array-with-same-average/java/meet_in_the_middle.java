class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return false;
        }
        int total = 0;
        for (int x : nums) {
            total += x;
        }
        int[] shifted = new int[n]; // x * n - total: a part has the right average iff its shifted sum is 0
        for (int i = 0; i < n; i++) {
            shifted[i] = nums[i] * n - total;
        }
        int mid = n / 2;
        Set<Integer> left = new HashSet<>(); // sums of the non-empty proper subsets of the left half
        int leftSize = mid;
        for (int mask = 1; mask < (1 << leftSize); mask++) {
            int s = 0;
            for (int b = 0; b < leftSize; b++) {
                if ((mask >> b & 1) == 1) {
                    s += shifted[b];
                }
            }
            if (s == 0) {
                return true; // a subset of the left half alone works (the right half is its non-empty complement part)
            }
            if (mask != (1 << leftSize) - 1) {
                left.add(s);
            }
        }
        int rightSize = n - mid;
        for (int mask = 1; mask < (1 << rightSize); mask++) {
            int s = 0;
            for (int b = 0; b < rightSize; b++) {
                if ((mask >> b & 1) == 1) {
                    s += shifted[mid + b];
                }
            }
            if (s == 0) {
                return true;
            }
            // combine with a left subset; excluding the two full halves avoids taking everything
            if (mask != (1 << rightSize) - 1 && left.contains(-s)) {
                return true;
            }
        }
        return false;
    }
}
