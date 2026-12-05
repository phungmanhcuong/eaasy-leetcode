class Solution {
    public double minimumAverage(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        double best = Double.MAX_VALUE;
        for (int i = 0, j = a.length - 1; i < j; i++, j--) { // smallest with largest
            best = Math.min(best, (a[i] + a[j]) / 2.0);
        }
        return best;
    }
}
