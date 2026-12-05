class Solution {
    private int b;
    private final Map<Long, Integer> memo = new HashMap<>();

    public int maxHappyGroups(int batchSize, int[] groups) {
        b = batchSize;
        int[] count = new int[b]; // how many groups have each remainder
        int happy = 0;
        for (int g : groups) {
            if (g % b == 0) {
                happy++; // remainder 0: never spoils the batch for anyone
            } else {
                count[g % b]++;
            }
        }
        return happy + best(count, 0);
    }

    /** Most happy groups among those in `count`, when `left` donuts of the current batch are already used. */
    private int best(int[] count, int left) {
        long key = 0;
        for (int c : count) {
            key = key * 31 + c; // the counts decide the state (left follows from them)
        }
        Integer cached = memo.get(key);
        if (cached != null) {
            return cached;
        }
        int result = 0;
        for (int r = 1; r < b; r++) {
            if (count[r] == 0) {
                continue;
            }
            count[r]--;
            int value = (left == 0 ? 1 : 0) + best(count, (left + r) % b); // happy if it starts a fresh batch
            count[r]++;
            result = Math.max(result, value);
        }
        memo.put(key, result);
        return result;
    }
}
