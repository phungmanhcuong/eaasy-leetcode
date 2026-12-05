class Solution {
    public int minChanges(int[] nums, int k) {
        final int values = 1024; // numbers are below 2^10
        final int none = Integer.MAX_VALUE / 2;
        int[] best = new int[values]; // best[x]: fewest changes so far with the chosen group values XOR-ing to x
        Arrays.fill(best, none);
        best[0] = 0;
        for (int g = 0; g < k; g++) {
            Map<Integer, Integer> count = new HashMap<>(); // values in group g (positions g, g + k, ...)
            int size = 0;
            for (int i = g; i < nums.length; i += k) {
                count.merge(nums[i], 1, Integer::sum);
                size++;
            }
            int prevMin = none;
            for (int v : best) {
                prevMin = Math.min(prevMin, v);
            }
            int[] next = new int[values];
            Arrays.fill(next, prevMin + size); // change the whole group to whatever value we need
            for (int x = 0; x < values; x++) {
                for (Map.Entry<Integer, Integer> e : count.entrySet()) { // or keep one of the values already here
                    int v = e.getKey();
                    if (best[x ^ v] < none) {
                        next[x] = Math.min(next[x], best[x ^ v] + size - e.getValue());
                    }
                }
            }
            best = next;
        }
        return best[0];
    }
}
