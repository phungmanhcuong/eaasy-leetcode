class Solution {
    public long putMarbles(int[] weights, int k) {
        int n = weights.length;
        long[] cuts = new long[n - 1]; // the cost a cut between i and i + 1 adds
        for (int i = 0; i + 1 < n; i++) {
            cuts[i] = (long) weights[i] + weights[i + 1];
        }
        Arrays.sort(cuts);
        long diff = 0;
        for (int i = 0; i < k - 1; i++) {
            diff += cuts[n - 2 - i] - cuts[i]; // the k - 1 biggest cuts minus the k - 1 smallest
        }
        return diff;
    }
}
