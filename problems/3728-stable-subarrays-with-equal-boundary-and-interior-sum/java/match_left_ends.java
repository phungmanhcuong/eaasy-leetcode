class Solution {
    public long countStableSubarrays(int[] capacity) {
        int n = capacity.length;
        long[] p = new long[n + 1]; // p[i]: sum of the first i numbers
        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + capacity[i];
        }
        Map<String, Integer> lefts = new HashMap<>(); // (value at l, p[l + 1]) -> how many l
        long count = 0;
        for (int r = 2; r < n; r++) {
            int l = r - 2; // this left end is now far enough back
            lefts.merge(capacity[l] + ":" + p[l + 1], 1, Integer::sum);
            long inside = p[r] - capacity[r]; // the sum between must equal capacity[r]
            count += lefts.getOrDefault(capacity[r] + ":" + inside, 0);
        }
        return count;
    }
}
