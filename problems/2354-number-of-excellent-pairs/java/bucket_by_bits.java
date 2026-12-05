class Solution {
    public long countExcellentPairs(int[] nums, int k) {
        long[] bucket = new long[31]; // how many distinct numbers have each bit count
        Set<Integer> seen = new HashSet<>();
        for (int x : nums) {
            if (seen.add(x)) { // duplicates do not create new pairs
                bucket[Integer.bitCount(x)]++;
            }
        }
        long pairs = 0;
        for (int a = 0; a <= 30; a++) {
            for (int b = 0; b <= 30; b++) {
                if (a + b >= k) {
                    pairs += bucket[a] * bucket[b]; // ordered pairs, a number may pair with itself
                }
            }
        }
        return pairs;
    }
}
