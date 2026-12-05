class Solution {
    public boolean canMakeEqual(int[] nums, int k) {
        return flipsNeeded(nums, 1) <= k || flipsNeeded(nums, -1) <= k;
    }

    /** Flips to make every number equal target, or a huge number if impossible. */
    private int flipsNeeded(int[] nums, int target) {
        int[] a = nums.clone();
        int flips = 0;
        for (int i = 0; i + 1 < a.length; i++) {
            if (a[i] != target) { // the only way left to fix a[i]
                a[i] = -a[i];
                a[i + 1] = -a[i + 1];
                flips++;
            }
        }
        return a[a.length - 1] == target ? flips : Integer.MAX_VALUE;
    }
}
