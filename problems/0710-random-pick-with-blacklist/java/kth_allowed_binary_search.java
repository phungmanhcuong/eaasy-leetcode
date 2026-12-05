class Solution {
    private final int[] black; // sorted
    private final int allowed;
    private final Random random = new Random();

    public Solution(int n, int[] blacklist) {
        black = blacklist.clone();
        Arrays.sort(black);
        allowed = n - black.length;
    }

    public int pick() {
        int r = random.nextInt(allowed); // the rank of the answer among the allowed numbers
        // black[i] - i = number of allowed values below black[i]; find how many blacklisted values precede rank r
        int lo = 0;
        int hi = black.length;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (black[mid] - mid <= r) {
                lo = mid + 1; // black[mid] lies before the r-th allowed number
            } else {
                hi = mid;
            }
        }
        return r + lo; // skip the lo blacklisted numbers that come first
    }
}
