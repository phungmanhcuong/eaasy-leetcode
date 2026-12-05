class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] a = nums.clone();
        int duplicate = -1;
        for (int i = 0; i < a.length; i++) {
            int v = Math.abs(a[i]); // the value originally stored here
            if (a[v - 1] < 0) {
                duplicate = v; // its cell was already marked: second occurrence
            } else {
                a[v - 1] = -a[v - 1];
            }
        }
        int missing = -1;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > 0) {
                missing = i + 1; // no value pointed at this cell
            }
        }
        return new int[] {duplicate, missing};
    }
}
