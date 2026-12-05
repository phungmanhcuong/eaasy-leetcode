class Solution {
    public int findKthLargest(int[] nums, int k) {
        int offset = 10000; // values lie in [-10^4, 10^4]
        int[] count = new int[2 * offset + 1];
        for (int x : nums) {
            count[x + offset]++;
        }
        for (int v = 2 * offset; v >= 0; v--) { // from the largest value downwards
            k -= count[v];
            if (k <= 0) {
                return v - offset;
            }
        }
        return -1; // not reached for a valid k
    }
}
