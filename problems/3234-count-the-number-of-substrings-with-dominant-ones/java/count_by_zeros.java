class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        List<Integer> zeros = new ArrayList<>(); // positions of the zeros seen so far
        long total = 0;
        for (int r = 0; r < n; r++) {
            if (s.charAt(r) == '0') {
                zeros.add(r);
            }
            int k = zeros.size();
            // z = 0: every start after the last zero works
            total += r - (k == 0 ? -1 : zeros.get(k - 1));
            for (int z = 1; z <= k && (long) z * z + z <= r + 1; z++) {
                int hi = zeros.get(k - z); // starts in (lo, hi] give exactly z zeros
                int lo = k - z - 1 >= 0 ? zeros.get(k - z - 1) : -1;
                int limit = r + 1 - z - z * z; // ones = (r - start + 1) - z must be at least z^2
                total += Math.max(0, Math.min(hi, limit) - lo);
            }
        }
        return (int) total;
    }
}
