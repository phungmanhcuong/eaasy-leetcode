class Solution {
    public int maxBalancedSubarray(int[] nums) {
        Map<Long, Integer> first = new HashMap<>(); // (running XOR, evens - odds) -> first index
        int x = 0;
        int bal = 0;
        first.put(key(0, 0), -1);
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            x ^= nums[i];
            bal += nums[i] % 2 == 0 ? 1 : -1;
            long k = key(x, bal);
            Integer at = first.putIfAbsent(k, i);
            if (at != null) {
                best = Math.max(best, i - at); // same state: XOR 0 and balanced in between
            }
        }
        return best;
    }

    private long key(int x, int bal) {
        return ((long) x << 20) ^ (bal + 200_000);
    }
}
