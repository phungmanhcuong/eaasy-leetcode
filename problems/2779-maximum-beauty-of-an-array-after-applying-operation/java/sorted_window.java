class Solution {
    public int maximumBeauty(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int best = 0;
        int left = 0;
        for (int right = 0; right < a.length; right++) {
            while (a[right] - a[left] > 2 * k) {
                left++; // too far apart to meet in the middle
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
