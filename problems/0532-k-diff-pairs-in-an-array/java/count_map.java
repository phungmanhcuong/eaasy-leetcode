class Solution {
    public int findPairs(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        int pairs = 0;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            if (k == 0) {
                if (e.getValue() >= 2) {
                    pairs++; // a pair (x, x) needs two copies
                }
            } else if (count.containsKey(e.getKey() + k)) {
                pairs++; // the pair (x, x + k), counted from its smaller member only
            }
        }
        return pairs;
    }
}
