class Solution {
    public int maxProductDifference(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        return a[n - 1] * a[n - 2] - a[0] * a[1]; // biggest pair minus smallest pair
    }
}
