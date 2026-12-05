class Solution {
    public int maximizeExpressionOfThree(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        return a[n - 1] + a[n - 2] - a[0]; // two largest plus, smallest minus
    }
}
