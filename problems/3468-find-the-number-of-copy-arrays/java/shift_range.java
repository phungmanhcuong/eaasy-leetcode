class Solution {
    public int countArrays(int[] original, int[][] bounds) {
        long lo = Long.MIN_VALUE;
        long hi = Long.MAX_VALUE;
        for (int i = 0; i < original.length; i++) {
            lo = Math.max(lo, (long) bounds[i][0] - original[i]); // the shift must keep copy[i] in range
            hi = Math.min(hi, (long) bounds[i][1] - original[i]);
        }
        return (int) Math.max(0, hi - lo + 1);
    }
}
