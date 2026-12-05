class Solution {
    public int minRemoval(int[] nums, int k) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int keep = 0;
        int i = 0;
        for (int j = 0; j < a.length; j++) {
            while ((long) a[j] > (long) a[i] * k) {
                i++; // the smallest is too small for this largest
            }
            keep = Math.max(keep, j - i + 1);
        }
        return a.length - keep;
    }
}
