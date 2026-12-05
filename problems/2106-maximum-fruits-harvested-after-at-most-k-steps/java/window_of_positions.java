class Solution {
    public int maxTotalFruits(int[][] fruits, int startPos, int k) {
        int best = 0;
        int sum = 0;
        int left = 0;
        for (int right = 0; right < fruits.length; right++) {
            sum += fruits[right][1];
            while (left <= right && cost(fruits[left][0], fruits[right][0], startPos) > k) {
                sum -= fruits[left++][1];
            }
            best = Math.max(best, sum);
        }
        return best;
    }

    /** Steps to visit every position from l to r, starting at start. */
    private int cost(int l, int r, int start) {
        int lo = Math.min(l, start);
        int hi = Math.max(r, start);
        return (hi - lo) + Math.min(start - lo, hi - start); // walk to the nearer end first, then turn back
    }
}
