class Solution {
    public long[] mostFrequentIDs(int[] nums, int[] freq) {
        Map<Integer, Long> count = new HashMap<>(); // ID -> how many of it
        TreeMap<Long, Integer> withCount = new TreeMap<>(); // count -> how many IDs have it
        long[] res = new long[nums.length];
        for (int i = 0; i < nums.length; i++) {
            long old = count.getOrDefault(nums[i], 0L);
            long now = old + freq[i];
            if (old > 0) {
                withCount.merge(old, -1, Integer::sum);
                if (withCount.get(old) == 0) {
                    withCount.remove(old);
                }
            }
            if (now > 0) {
                withCount.merge(now, 1, Integer::sum);
            }
            count.put(nums[i], now);
            res[i] = withCount.isEmpty() ? 0 : withCount.lastKey(); // the biggest count right now
        }
        return res;
    }
}
