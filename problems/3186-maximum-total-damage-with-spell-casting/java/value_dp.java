class Solution {
    public long maximumTotalDamage(int[] power) {
        TreeMap<Integer, Long> damage = new TreeMap<>(); // value -> total damage of all its copies
        for (int p : power) {
            damage.merge(p, (long) p, Long::sum);
        }
        int m = damage.size();
        int[] vals = new int[m];
        long[] total = new long[m];
        int k = 0;
        for (Map.Entry<Integer, Long> e : damage.entrySet()) {
            vals[k] = e.getKey();
            total[k++] = e.getValue();
        }
        long[] best = new long[m + 1]; // best[i]: using values among the first i
        int j = 0; // values before index j are more than 2 below vals[i]
        for (int i = 0; i < m; i++) {
            while (vals[j] < vals[i] - 2) {
                j++;
            }
            best[i + 1] = Math.max(best[i], total[i] + best[j]); // skip it, or take all its copies
        }
        return best[m];
    }
}
