class Solution {
    public int absDifference(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        int diff = 0;
        for (int i = 0; i < k; i++) {
            diff += a[n - 1 - i] - a[i]; // k largest minus k smallest
        }
        return Math.abs(diff);
    }
}
