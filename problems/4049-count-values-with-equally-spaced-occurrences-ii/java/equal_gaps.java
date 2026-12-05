class Solution {
    public int countSpecialIntegers(int[] nums) {
        Map<Integer, List<Integer>> where = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            where.computeIfAbsent(nums[i], z -> new ArrayList<>()).add(i);
        }
        int special = 0;
        for (List<Integer> p : where.values()) {
            if (p.size() < 3) {
                continue;
            }
            int gap = p.get(1) - p.get(0);
            boolean equal = true;
            for (int t = 2; t < p.size() && equal; t++) {
                equal = p.get(t) - p.get(t - 1) == gap;
            }
            if (equal) {
                special++;
            }
        }
        return special;
    }
}
