class Solution {
    public int minPairSum(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int best = 0;
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            best = Math.max(best, a[i] + a[j]); // small with large keeps every sum low
        }
        return best;
    }
}
