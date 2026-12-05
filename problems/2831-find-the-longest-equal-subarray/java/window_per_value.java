class Solution {
    public int longestEqualSubarray(List<Integer> nums, int k) {
        Map<Integer, List<Integer>> where = new HashMap<>(); // value -> indexes where it appears
        for (int i = 0; i < nums.size(); i++) {
            where.computeIfAbsent(nums.get(i), v -> new ArrayList<>()).add(i);
        }
        int best = 0;
        for (List<Integer> idx : where.values()) {
            int l = 0;
            for (int r = 0; r < idx.size(); r++) {
                // other numbers between copies l and r = their span minus the copies themselves
                while (idx.get(r) - idx.get(l) + 1 - (r - l + 1) > k) {
                    l++;
                }
                best = Math.max(best, r - l + 1);
            }
        }
        return best;
    }
}
