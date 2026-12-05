class Solution {
    public long countInterestingSubarrays(List<Integer> nums, int modulo, int k) {
        Map<Integer, Integer> seen = new HashMap<>(); // prefix count % modulo -> how many prefixes
        seen.put(0, 1); // the empty prefix
        int p = 0; // how many numbers so far have nums[i] % modulo == k
        long total = 0;
        for (int x : nums) {
            if (x % modulo == k) {
                p++;
            }
            int want = ((p - k) % modulo + modulo) % modulo; // an earlier prefix with this remainder works
            total += seen.getOrDefault(want, 0);
            seen.merge(p % modulo, 1, Integer::sum);
        }
        return total;
    }
}
