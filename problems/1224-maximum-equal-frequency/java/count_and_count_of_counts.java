class Solution {
    public int maxEqualFreq(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>(); // value -> occurrences so far
        Map<Integer, Integer> values = new HashMap<>(); // occurrences -> number of values with exactly that many
        int maxCount = 0;
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            int before = count.getOrDefault(nums[i], 0);
            if (before > 0) {
                values.merge(before, -1, Integer::sum);
            }
            int now = before + 1;
            count.put(nums[i], now);
            values.merge(now, 1, Integer::sum);
            maxCount = Math.max(maxCount, now);
            int length = i + 1;
            boolean good =
                maxCount == 1 // all values occur once: remove any one
                || (values.get(maxCount) * maxCount + 1 == length) // one extra value that occurs exactly once
                || (values.get(maxCount) == 1
                    && (long) (maxCount - 1) * (values.getOrDefault(maxCount - 1, 0) + 1) + 1 == length);
            // the last case: a single value occurs maxCount times, every other value maxCount - 1 times
            if (good) {
                best = length;
            }
        }
        return best;
    }
}
