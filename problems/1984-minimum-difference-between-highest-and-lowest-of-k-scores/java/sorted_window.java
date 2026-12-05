class Solution {
    public int minimumDifference(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int best = Integer.MAX_VALUE;
        for (int i = 0; i + k - 1 < a.length; i++) {
            best = Math.min(best, a[i + k - 1] - a[i]); // k neighbours in sorted order
        }
        return best;
    }
}
