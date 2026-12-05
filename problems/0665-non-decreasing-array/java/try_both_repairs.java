class Solution {
    public boolean checkPossibility(int[] nums) {
        for (int i = 0; i + 1 < nums.length; i++) {
            if (nums[i] > nums[i + 1]) {
                // one of the two elements of the first descent has to change
                int[] lowered = nums.clone();
                lowered[i] = nums[i + 1];
                int[] raised = nums.clone();
                raised[i + 1] = nums[i];
                return sorted(lowered) || sorted(raised);
            }
        }
        return true;
    }

    private boolean sorted(int[] a) {
        for (int i = 0; i + 1 < a.length; i++) {
            if (a[i] > a[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
