class Solution {
    public int minOperations(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        int ops = 0;
        for (int c : count.values()) {
            if (c == 1) {
                return -1; // a lone number can never be removed
            }
            ops += (c + 2) / 3; // as many 3s as possible, the rest in 2s
        }
        return ops;
    }
}
