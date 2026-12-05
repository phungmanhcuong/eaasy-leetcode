class Solution {
    public int numberWays(List<List<Integer>> hats) {
        final int mod = 1_000_000_007;
        int n = hats.size();
        List<List<Integer>> likedBy = new ArrayList<>(); // hat -> people who like it
        for (int h = 0; h <= 40; h++) {
            likedBy.add(new ArrayList<>());
        }
        for (int p = 0; p < n; p++) {
            for (int h : hats.get(p)) {
                likedBy.get(h).add(p);
            }
        }
        long[] ways = new long[1 << n]; // ways[mask]: assignments where exactly the people in mask have hats
        ways[0] = 1;
        for (int h = 1; h <= 40; h++) {
            // go through masks from high to low so each hat is given at most once
            for (int mask = (1 << n) - 1; mask >= 0; mask--) {
                for (int p : likedBy.get(h)) {
                    if ((mask & (1 << p)) != 0) {
                        ways[mask] = (ways[mask] + ways[mask ^ (1 << p)]) % mod; // hat h goes to person p
                    }
                }
            }
        }
        return (int) ways[(1 << n) - 1];
    }
}
