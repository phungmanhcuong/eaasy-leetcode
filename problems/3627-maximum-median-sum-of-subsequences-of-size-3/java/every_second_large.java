class Solution {
    public long maximumMedianSum(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        long sum = 0;
        for (int t = 0; t < n / 3; t++) {
            sum += a[n - 2 - 2 * t]; // the 2nd, 4th, 6th, ... largest
        }
        return sum;
    }
}
