class Solution {
    public int minimizeSum(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        // the changed numbers copy others (low score 0); what is left decides the high score
        return Math.min(a[n - 1] - a[2], Math.min(a[n - 3] - a[0], a[n - 2] - a[1]));
    }
}
