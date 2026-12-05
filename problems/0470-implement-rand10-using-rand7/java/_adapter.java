class Adapter {
    /**
     * args: [number of draws]. Returns "uniform" when every result is in 1..10, each value appears within 7 % of
     * its expected count, and rand7 is called at most 3 times per draw on average.
     */
    static Object run(List<Object> args) {
        int n = ((Number) args.get(0)).intValue();
        Solution sol = new Solution();
        SolBase.calls = 0;
        int[] count = new int[11];
        for (int i = 0; i < n; i++) {
            int r = sol.rand10();
            if (r < 1 || r > 10) {
                return "rand10 returned " + r;
            }
            count[r]++;
        }
        double expected = n / 10.0;
        for (int v = 1; v <= 10; v++) {
            if (count[v] < expected * 0.93 || count[v] > expected * 1.07) {
                return "not uniform: " + v + " drawn " + count[v] + " times, expected about " + (int) expected;
            }
        }
        double perDraw = (double) SolBase.calls / n;
        if (perDraw > 3.0) {
            return "too many calls of rand7 per draw: " + perDraw;
        }
        return "uniform";
    }
}
