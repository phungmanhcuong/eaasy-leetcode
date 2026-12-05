class Solution {
    public int longestSubarray(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n + 1]; // prefix sums mod k
        for (int i = 0; i < n; i++) {
            res[i + 1] = (int) (((res[i] + (long) nums[i]) % k + k) % k);
        }
        int[] first = new int[k];
        int[] last = new int[k];
        Arrays.fill(first, -1);
        for (int i = 0; i <= n; i++) {
            if (first[res[i]] < 0) {
                first[res[i]] = i;
            }
            last[res[i]] = i;
        }
        List<Integer> present = new ArrayList<>(); // residues that appear, as end candidates
        for (int r = 0; r < k; r++) {
            if (first[r] >= 0) {
                present.add(r);
            }
        }
        int best = 0;
        for (int r : present) {
            best = Math.max(best, last[r] - first[r]); // divisible without any change
        }
        Integer[] starts = present.toArray(new Integer[0]);
        Arrays.sort(starts, (a, b) -> Integer.compare(first[b], first[a])); // starts from right to left
        int[] nearest = new int[k]; // nearest index m >= current start with 2 * nums[m] mod k = c
        Arrays.fill(nearest, Integer.MAX_VALUE);
        int pos = n - 1;
        for (int a : starts) {
            int start = first[a];
            while (pos >= start) {
                int c = (int) (((2L * nums[pos]) % k + k) % k);
                nearest[c] = pos;
                pos--;
            }
            for (int b : present) {
                int end = last[b]; // the subarray is nums[start .. end - 1]
                if (end <= start || end - start <= best) {
                    continue;
                }
                int c = ((b - a) % k + k) % k;
                if (nearest[c] <= end - 1) { // some element inside can be negated
                    best = end - start;
                }
            }
        }
        return best;
    }
}
