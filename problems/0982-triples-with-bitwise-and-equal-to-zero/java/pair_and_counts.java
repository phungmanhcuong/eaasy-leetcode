class Solution {
    public int countTriplets(int[] nums) {
        Map<Integer, Integer> pairs = new HashMap<>(); // value of nums[i] & nums[j] -> number of ordered pairs
        for (int a : nums) {
            for (int b : nums) {
                pairs.merge(a & b, 1, Integer::sum);
            }
        }
        int total = 0;
        for (int c : nums) {
            for (Map.Entry<Integer, Integer> e : pairs.entrySet()) {
                if ((e.getKey() & c) == 0) {
                    total += e.getValue();
                }
            }
        }
        return total;
    }
}
