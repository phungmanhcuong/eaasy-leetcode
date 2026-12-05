class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int[] a = nums.clone();
        int lo = 0;
        int hi = a.length - 1;
        while (lo < hi) {
            if (a[lo] % 2 == 0) {
                lo++; // already on the correct side
            } else if (a[hi] % 2 == 1) {
                hi--;
            } else {
                int t = a[lo]; // an odd value on the left and an even value on the right: exchange them
                a[lo++] = a[hi];
                a[hi--] = t;
            }
        }
        return a;
    }
}
