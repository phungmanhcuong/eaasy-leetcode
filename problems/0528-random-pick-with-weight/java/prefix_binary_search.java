class Solution {
    private final int[] prefix; // prefix[i] = w[0] + ... + w[i]
    private final Random random = new Random();

    public Solution(int[] w) {
        prefix = new int[w.length];
        int sum = 0;
        for (int i = 0; i < w.length; i++) {
            sum += w[i];
            prefix[i] = sum;
        }
    }

    public int pickIndex() {
        int target = random.nextInt(prefix[prefix.length - 1]); // 0 .. total - 1: one of the "tickets"
        int lo = 0;
        int hi = prefix.length - 1; // first index whose prefix sum exceeds target
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (prefix[mid] > target) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
