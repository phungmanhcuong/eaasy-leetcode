class Solution {
    public int alternatingXOR(int[] nums, int target1, int target2) {
        final long mod = 1_000_000_007L;
        Map<Integer, Long> evenEnd = new HashMap<>(); // prefix XOR -> ways with an even number of blocks so far
        Map<Integer, Long> oddEnd = new HashMap<>(); // ... with an odd number of blocks
        evenEnd.put(0, 1L); // the empty start
        int p = 0;
        long odd = 0;
        long even = 0;
        for (int x : nums) {
            p ^= x;
            odd = evenEnd.getOrDefault(p ^ target1, 0L); // next block should be target1
            even = oddEnd.getOrDefault(p ^ target2, 0L); // next block should be target2
            oddEnd.merge(p, odd, (a, b) -> (a + b) % mod);
            evenEnd.merge(p, even, (a, b) -> (a + b) % mod);
        }
        return (int) ((odd + even) % mod); // partitions that end exactly at the last number
    }
}
