class Solution {
    public int arrayNesting(int[] nums) {
        int[] a = nums.clone(); // the marking destroys the array: work on a copy
        int best = 0;
        for (int start = 0; start < a.length; start++) {
            int length = 0;
            int i = start;
            while (a[i] >= 0) {
                int next = a[i];
                a[i] = -1; // visited
                i = next;
                length++;
            }
            best = Math.max(best, length);
        }
        return best;
    }
}
