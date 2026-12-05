class Solution {
    public int maximumProduct(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        // three largest, or the two most negative (a positive product) times the largest
        return Math.max(a[n - 1] * a[n - 2] * a[n - 3], a[0] * a[1] * a[n - 1]);
    }
}
