class Adapter {
    /** args: [nums, targets]. For every target, draws many times; "uniform" when each of its indices is equally likely. */
    static Object run(List<Object> args) {
        List<?> vals = (List<?>) args.get(0);
        int n = vals.size();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = ((Number) vals.get(i)).intValue();
        }
        int[] given = nums.clone();
        Solution sol = new Solution(nums);
        int per = 10000; // expected number of draws per index
        for (Object o : (List<?>) args.get(1)) {
            int target = ((Number) o).intValue();
            int copies = 0;
            for (int x : given) {
                if (x == target) {
                    copies++;
                }
            }
            int[] seen = new int[n];
            for (int t = 0; t < per * copies; t++) {
                int i = sol.pick(target);
                if (i < 0 || i >= n || given[i] != target) {
                    return "pick(" + target + ") returned " + i + ", which does not hold the target";
                }
                seen[i]++;
            }
            for (int i = 0; i < n; i++) {
                if (given[i] == target && (seen[i] < per * 0.93 || seen[i] > per * 1.07)) {
                    return "not uniform: index " + i + " picked " + seen[i] + " times, expected about " + per;
                }
            }
        }
        return "uniform";
    }
}
