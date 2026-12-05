class Solution {
    public int triangleNumber(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int count = 0;
        for (int k = a.length - 1; k >= 2; k--) { // a[k] is the longest side
            int lo = 0;
            int hi = k - 1;
            while (lo < hi) {
                if (a[lo] + a[hi] > a[k]) {
                    count += hi - lo; // every index between lo and hi - 1 also works with hi
                    hi--;
                } else {
                    lo++; // too short even with the largest partner available: lo is useless for this hi
                }
            }
        }
        return count;
    }
}
