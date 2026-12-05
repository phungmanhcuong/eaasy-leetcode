class Solution {
    public int findValueOfPartition(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int best = Integer.MAX_VALUE;
        for (int i = 1; i < a.length; i++) {
            best = Math.min(best, a[i] - a[i - 1]); // split between these two
        }
        return best;
    }
}
