class Solution {
    public long perfectPairs(int[] nums) {
        int n = nums.length;
        long[] a = new long[n];
        for (int i = 0; i < n; i++) {
            a[i] = Math.abs((long) nums[i]);
        }
        Arrays.sort(a);
        long count = 0;
        int i = 0;
        for (int j = 0; j < n; j++) {
            while (2 * a[i] < a[j]) {
                i++; // too small to pair with a[j]
            }
            count += j - i; // every value from i to j - 1 works with a[j]
        }
        return count;
    }
}
