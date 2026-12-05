class Solution {
    public int getMaxLen(int[] nums) {
        int pos = 0; // longest subarray ending here with a positive product
        int neg = 0; // ... with a negative product
        int best = 0;
        for (int x : nums) {
            if (x == 0) {
                pos = 0; // nothing can continue through a zero
                neg = 0;
            } else if (x > 0) {
                pos = pos + 1;
                neg = neg > 0 ? neg + 1 : 0;
            } else { // a negative number flips the sign
                int oldPos = pos;
                pos = neg > 0 ? neg + 1 : 0;
                neg = oldPos + 1;
            }
            best = Math.max(best, pos);
        }
        return best;
    }
}
