class Solution {
    public int maximizeSquareArea(int m, int n, int[] hFences, int[] vFences) {
        Set<Integer> rowGaps = gaps(hFences, m);
        long best = -1;
        for (int g : gaps(vFences, n)) {
            if (rowGaps.contains(g)) {
                best = Math.max(best, g); // this side fits both ways
            }
        }
        return best == -1 ? -1 : (int) (best * best % 1_000_000_007);
    }

    /** Every distance between two fences, counting the borders at 1 and last. */
    private Set<Integer> gaps(int[] fences, int last) {
        int[] f = Arrays.copyOf(fences, fences.length + 2);
        f[fences.length] = 1;
        f[fences.length + 1] = last;
        Set<Integer> res = new HashSet<>();
        for (int i = 0; i < f.length; i++) {
            for (int j = i + 1; j < f.length; j++) {
                res.add(Math.abs(f[i] - f[j]));
            }
        }
        return res;
    }
}
