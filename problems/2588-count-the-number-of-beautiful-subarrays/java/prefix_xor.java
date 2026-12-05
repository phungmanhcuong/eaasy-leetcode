class Solution {
    public long beautifulSubarrays(int[] nums) {
        Map<Integer, Integer> seen = new HashMap<>(); // prefix XOR -> how many times so far
        seen.put(0, 1);
        int x = 0;
        long count = 0;
        for (int v : nums) {
            x ^= v;
            count += seen.getOrDefault(x, 0); // equal prefixes enclose a subarray with XOR 0
            seen.merge(x, 1, Integer::sum);
        }
        return count;
    }
}
