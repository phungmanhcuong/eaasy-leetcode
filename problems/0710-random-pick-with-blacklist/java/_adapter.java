class Adapter {
    /**
     * args: [n, blacklist]. With at most 50 allowed numbers: "uniform" when each is picked about equally often
     * (within 7 %). Otherwise "valid" when 20000 picks are all allowed and well spread.
     */
    static Object run(List<Object> args) {
        int n = ((Number) args.get(0)).intValue();
        List<?> list = (List<?>) args.get(1);
        int[] black = new int[list.size()];
        Set<Integer> blocked = new HashSet<>();
        for (int i = 0; i < black.length; i++) {
            black[i] = ((Number) list.get(i)).intValue();
            blocked.add(black[i]);
        }
        Solution sol = new Solution(n, black.clone());
        int allowed = n - black.length;
        if (allowed > 50) {
            Set<Integer> seen = new HashSet<>();
            for (int t = 0; t < 20000; t++) {
                int x = sol.pick();
                if (x < 0 || x >= n || blocked.contains(x)) {
                    return "pick returned " + x;
                }
                seen.add(x);
            }
            return seen.size() > 15000 ? "valid" : "only " + seen.size() + " distinct values in 20000 picks";
        }
        int per = 10000;
        Map<Integer, Integer> hits = new HashMap<>();
        for (int t = 0; t < per * allowed; t++) {
            int x = sol.pick();
            if (x < 0 || x >= n || blocked.contains(x)) {
                return "pick returned " + x;
            }
            hits.merge(x, 1, Integer::sum);
        }
        for (int x = 0; x < n; x++) {
            if (blocked.contains(x)) {
                continue;
            }
            int h = hits.getOrDefault(x, 0);
            if (h < per * 0.93 || h > per * 1.07) {
                return "not uniform: " + x + " picked " + h + " times, expected about " + per;
            }
        }
        return "uniform";
    }
}
