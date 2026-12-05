class Solution {
    public long countSubarrays(int[] nums, int k) {
        Map<Integer, Long> ending = new HashMap<>(); // AND value -> how many subarrays ending here have it
        long total = 0;
        for (int x : nums) {
            Map<Integer, Long> next = new HashMap<>();
            next.put(x, 1L); // the subarray with just x
            for (Map.Entry<Integer, Long> e : ending.entrySet()) {
                next.merge(e.getKey() & x, e.getValue(), Long::sum); // extend by x
            }
            total += next.getOrDefault(k, 0L);
            ending = next;
        }
        return total;
    }
}
