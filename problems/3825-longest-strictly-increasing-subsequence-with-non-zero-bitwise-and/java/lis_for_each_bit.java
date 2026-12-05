class Solution {
    public int longestSubsequence(int[] nums) {
        int best = 0;
        int[] tails = new int[nums.length]; // tails[len - 1] = smallest end of an increasing run of that length
        for (int bit = 0; bit < 30; bit++) {
            int size = 0;
            for (int x : nums) {
                if ((x >> bit & 1) == 0) {
                    continue; // only numbers with this bit
                }
                int lo = 0;
                int hi = size;
                while (lo < hi) { // first tail >= x (strictly increasing)
                    int mid = (lo + hi) / 2;
                    if (tails[mid] < x) {
                        lo = mid + 1;
                    } else {
                        hi = mid;
                    }
                }
                tails[lo] = x;
                if (lo == size) {
                    size++;
                }
            }
            best = Math.max(best, size);
        }
        return best;
    }
}
