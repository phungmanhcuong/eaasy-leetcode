class Adapter {
    /**
     * args: [nums]. Checks that shuffle returns a permutation, that reset returns the original order, and that the
     * shuffle is uniform (all orders for up to 3 elements; every value at every position for more). Returns "ok".
     */
    static Object run(List<Object> args) {
        List<?> vals = (List<?>) args.get(0);
        int n = vals.size();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = ((Number) vals.get(i)).intValue();
        }
        int[] original = nums.clone();
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        Solution sol = new Solution(nums);
        int perms = 1;
        for (int i = 2; i <= n; i++) {
            perms *= i;
        }
        boolean full = n <= 3; // count whole permutations only when there are few
        int per = 10000;
        int trials = per * (full ? perms : n);
        Map<String, Integer> orders = new HashMap<>();
        int[][] at = new int[n][n]; // at[pos][k]: how often the k-th original value landed at position pos
        for (int t = 0; t < trials; t++) {
            int[] s = sol.shuffle();
            int[] check = s.clone();
            Arrays.sort(check);
            if (!Arrays.equals(check, sorted)) {
                return "shuffle returned " + Arrays.toString(s) + ", which is not a permutation of the input";
            }
            if (full) {
                orders.merge(Arrays.toString(s), 1, Integer::sum);
            } else {
                for (int pos = 0; pos < n; pos++) {
                    for (int k = 0; k < n; k++) {
                        if (s[pos] == original[k]) {
                            at[pos][k]++;
                        }
                    }
                }
            }
            if (t % 1000 == 0 && !Arrays.equals(sol.reset(), original)) {
                return "reset did not return the original order";
            }
        }
        if (full) {
            if (orders.size() != perms) {
                return "only " + orders.size() + " of " + perms + " orders were produced";
            }
            for (Map.Entry<String, Integer> e : orders.entrySet()) {
                if (e.getValue() < per * 0.93 || e.getValue() > per * 1.07) {
                    return "not uniform: order " + e.getKey() + " produced " + e.getValue() + " times, expected about " + per;
                }
            }
        } else {
            for (int pos = 0; pos < n; pos++) {
                for (int k = 0; k < n; k++) {
                    if (at[pos][k] < per * 0.93 || at[pos][k] > per * 1.07) {
                        return "not uniform: value " + original[k] + " at position " + pos + " " + at[pos][k] + " times, expected about " + per;
                    }
                }
            }
        }
        return Arrays.equals(sol.reset(), original) ? "ok" : "reset did not return the original order";
    }
}
