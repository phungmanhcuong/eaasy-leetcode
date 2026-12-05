class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        Map<Integer, Integer> ways = new HashMap<>(); // running total -> number of sign choices that give it
        ways.put(0, 1);
        for (int x : nums) {
            Map<Integer, Integer> next = new HashMap<>();
            for (Map.Entry<Integer, Integer> e : ways.entrySet()) {
                next.merge(e.getKey() + x, e.getValue(), Integer::sum);
                next.merge(e.getKey() - x, e.getValue(), Integer::sum);
            }
            ways = next;
        }
        return ways.getOrDefault(target, 0);
    }
}
