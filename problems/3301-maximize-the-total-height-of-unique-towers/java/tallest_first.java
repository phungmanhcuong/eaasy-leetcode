class Solution {
    public long maximumTotalSum(int[] maximumHeight) {
        int[] h = maximumHeight.clone();
        Arrays.sort(h);
        long total = 0;
        long prev = Long.MAX_VALUE; // the height given to the previous (taller) tower
        for (int i = h.length - 1; i >= 0; i--) {
            long height = Math.min(h[i], prev - 1); // within its limit, and different from all taller ones
            if (height <= 0) {
                return -1; // no positive height left
            }
            total += height;
            prev = height;
        }
        return total;
    }
}
