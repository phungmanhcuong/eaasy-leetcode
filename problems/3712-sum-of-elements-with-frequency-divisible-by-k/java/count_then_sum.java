class Solution {
    public int sumDivisibleByK(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        int sum = 0;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            if (e.getValue() % k == 0) {
                sum += e.getKey() * e.getValue(); // every copy counts
            }
        }
        return sum;
    }
}
