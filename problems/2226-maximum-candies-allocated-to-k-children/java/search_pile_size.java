class Solution {
    public int maximumCandies(int[] candies, long k) {
        int lo = 0;
        int hi = 10_000_000;
        while (lo < hi) { // the largest share that k children can all get
            int mid = (lo + hi + 1) / 2;
            long children = 0;
            for (int c : candies) {
                children += c / mid; // a pile can be split, never merged
            }
            if (children >= k) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }
}
