class Solution {
    public int maxSumDistinctTriplet(int[] x, int[] y) {
        Map<Integer, Integer> best = new HashMap<>(); // x value -> its largest y
        for (int i = 0; i < x.length; i++) {
            best.merge(x[i], y[i], Math::max);
        }
        if (best.size() < 3) {
            return -1; // not enough different x values
        }
        List<Integer> vals = new ArrayList<>(best.values());
        vals.sort(Collections.reverseOrder());
        return vals.get(0) + vals.get(1) + vals.get(2);
    }
}
