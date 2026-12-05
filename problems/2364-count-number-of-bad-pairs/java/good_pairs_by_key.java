class Solution {
    public long countBadPairs(int[] nums) {
        Map<Integer, Integer> seen = new HashMap<>(); // nums[i] - i -> how many so far
        long good = 0;
        for (int i = 0; i < nums.length; i++) {
            int key = nums[i] - i;
            good += seen.getOrDefault(key, 0); // good pairs with every earlier equal key
            seen.merge(key, 1, Integer::sum);
        }
        long n = nums.length;
        return n * (n - 1) / 2 - good; // all pairs minus the good ones
    }
}
