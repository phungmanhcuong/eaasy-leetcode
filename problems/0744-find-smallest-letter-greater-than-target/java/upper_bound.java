class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        int lo = 0;
        int hi = letters.length; // the first index with letters[i] > target lies in [lo, hi]
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (letters[mid] <= target) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return letters[lo % letters.length]; // lo == length means "none": wrap to the first letter
    }
}
