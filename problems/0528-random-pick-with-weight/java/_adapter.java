class Adapter {
    /** args: [weights]. "proportional" when every index is picked in proportion to its weight (within 7 %). */
    static Object run(List<Object> args) {
        List<?> list = (List<?>) args.get(0);
        int k = list.size();
        int[] w = new int[k];
        long total = 0;
        for (int i = 0; i < k; i++) {
            w[i] = ((Number) list.get(i)).intValue();
            total += w[i];
        }
        int[] given = w.clone();
        Solution sol = new Solution(w);
        int perUnit = 8000; // expected picks per unit of weight
        long n = perUnit * total;
        int[] hits = new int[k];
        for (long t = 0; t < n; t++) {
            int i = sol.pickIndex();
            if (i < 0 || i >= k) {
                return "pickIndex returned " + i;
            }
            hits[i]++;
        }
        for (int i = 0; i < k; i++) {
            double expected = (double) perUnit * given[i];
            if (hits[i] < expected * 0.93 || hits[i] > expected * 1.07) {
                return "not proportional: index " + i + " picked " + hits[i] + " times, expected about " + (long) expected;
            }
        }
        return "proportional";
    }
}
