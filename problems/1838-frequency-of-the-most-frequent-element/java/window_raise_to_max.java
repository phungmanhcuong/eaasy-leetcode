class Solution {
    public int maxFrequency(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        long sum = 0; // sum of the window
        int left = 0;
        int best = 1;
        for (int right = 0; right < a.length; right++) {
            sum += a[right];
            // cost to raise every number in the window up to a[right]
            while ((long) a[right] * (right - left + 1) - sum > k) {
                sum -= a[left++];
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
