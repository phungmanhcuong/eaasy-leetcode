class Solution {
    public boolean checkPossibility(int[] nums) {
        int[] a = nums.clone();
        boolean changed = false;
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] <= a[i]) {
                continue;
            }
            if (changed) {
                return false; // a second descent
            }
            changed = true;
            if (i < 2 || a[i - 2] <= a[i]) {
                a[i - 1] = a[i]; // lower the left element: nothing to its right is affected
            } else {
                a[i] = a[i - 1]; // a[i] is below a[i - 2] as well: it has to be raised
            }
        }
        return true;
    }
}
