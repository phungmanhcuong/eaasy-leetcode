class Solution {
    public int lengthOfLIS(int[] nums) {
        int[] tails = new int[nums.length]; // tails[k]: smallest last value of an increasing subsequence of length k + 1
        int size = 0;
        for (int x : nums) {
            int lo = 0;
            int hi = size; // first position whose tail is >= x
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (tails[mid] < x) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            tails[lo] = x; // x becomes a better (smaller) tail for length lo + 1
            if (lo == size) {
                size++; // x is larger than every tail: a longer subsequence exists now
            }
        }
        return size;
    }
}
