class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        int[][] env = envelopes.clone();
        // width ascending; for equal widths height DESCENDING, so that two of them can never both be picked
        Arrays.sort(env, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        int[] tails = new int[env.length]; // problem 300: smallest last height of a chain of each length
        int size = 0;
        for (int[] e : env) {
            int h = e[1];
            int lo = 0;
            int hi = size;
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (tails[mid] < h) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            tails[lo] = h;
            if (lo == size) {
                size++;
            }
        }
        return size;
    }
}
