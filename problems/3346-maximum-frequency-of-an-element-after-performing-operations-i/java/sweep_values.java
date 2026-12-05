class Solution {
    public int maxFrequency(int[] nums, int k, int numOperations) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        int size = max + k + 2;
        int[] count = new int[size];
        for (int x : nums) {
            count[x]++;
        }
        int[] pre = new int[size + 1]; // pre[v]: how many numbers are below v
        for (int v = 0; v < size; v++) {
            pre[v + 1] = pre[v] + count[v];
        }
        int best = 0;
        for (int v = 1; v < size; v++) { // the target value
            int lo = Math.max(0, v - k);
            int hi = Math.min(size - 1, v + k);
            int near = pre[hi + 1] - pre[lo]; // numbers that can reach v
            best = Math.max(best, count[v] + Math.min(numOperations, near - count[v]));
        }
        return best;
    }
}
