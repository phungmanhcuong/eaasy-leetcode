class Solution {
    public int findLHS(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            count.merge(x, 1, Integer::sum);
        }
        int best = 0;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            Integer above = count.get(e.getKey() + 1);
            if (above != null) { // both values must be present: the difference has to be exactly 1
                best = Math.max(best, e.getValue() + above);
            }
        }
        return best;
    }
}
