class Solution {
    public int countPairs(int[] deliciousness) {
        Map<Integer, Integer> seen = new HashMap<>(); // dishes met so far
        long pairs = 0;
        for (int d : deliciousness) {
            for (int p = 1; p <= (1 << 21); p <<= 1) { // two dishes add up to at most 2^21
                pairs += seen.getOrDefault(p - d, 0);
            }
            seen.merge(d, 1, Integer::sum);
        }
        return (int) (pairs % 1_000_000_007);
    }
}
