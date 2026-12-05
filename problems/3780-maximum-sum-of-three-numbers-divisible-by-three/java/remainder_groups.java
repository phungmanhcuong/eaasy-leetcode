class Solution {
    public int maximumSum(int[] nums) {
        List<List<Integer>> byRem = new ArrayList<>();
        for (int r = 0; r < 3; r++) {
            byRem.add(new ArrayList<>());
        }
        for (int x : nums) {
            byRem.get(x % 3).add(x);
        }
        for (List<Integer> g : byRem) {
            g.sort(Collections.reverseOrder()); // largest first
        }
        int best = 0;
        for (int r = 0; r < 3; r++) { // three with the same remainder
            List<Integer> g = byRem.get(r);
            if (g.size() >= 3) {
                best = Math.max(best, g.get(0) + g.get(1) + g.get(2));
            }
        }
        if (!byRem.get(0).isEmpty() && !byRem.get(1).isEmpty() && !byRem.get(2).isEmpty()) { // one of each
            best = Math.max(best, byRem.get(0).get(0) + byRem.get(1).get(0) + byRem.get(2).get(0));
        }
        return best;
    }
}
