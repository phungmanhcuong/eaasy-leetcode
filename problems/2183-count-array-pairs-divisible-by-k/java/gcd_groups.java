class Solution {
    public long countPairs(int[] nums, int k) {
        Map<Long, Long> groups = new HashMap<>(); // gcd(x, k) -> how many numbers have it
        for (int x : nums) {
            groups.merge(gcd(x, k), 1L, Long::sum);
        }
        long pairs = 0;
        for (Map.Entry<Long, Long> a : groups.entrySet()) {
            for (Map.Entry<Long, Long> b : groups.entrySet()) {
                if (a.getKey() * b.getKey() % k != 0) {
                    continue;
                }
                if (a.getKey() < b.getKey()) {
                    pairs += a.getValue() * b.getValue(); // two different groups
                } else if (a.getKey().equals(b.getKey())) {
                    pairs += a.getValue() * (a.getValue() - 1) / 2; // two numbers from one group
                }
            }
        }
        return pairs;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
