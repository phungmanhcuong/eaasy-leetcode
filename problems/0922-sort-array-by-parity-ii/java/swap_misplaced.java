class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int[] a = nums.clone();
        int odd = 1; // scans the odd indices for an even value
        for (int even = 0; even < a.length; even += 2) {
            if (a[even] % 2 == 1) { // misplaced: an odd value at an even index
                while (a[odd] % 2 == 1) {
                    odd += 2; // a misplaced even value must exist: the counts are balanced
                }
                int t = a[even];
                a[even] = a[odd];
                a[odd] = t;
            }
        }
        return a;
    }
}
