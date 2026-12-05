class Solution {
    public int countSpecialIntegers(int[] nums) {
        Map<Integer, List<Integer>> where = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            where.computeIfAbsent(nums[i], z -> new ArrayList<>()).add(i);
        }
        int special = 0;
        for (List<Integer> p : where.values()) {
            if (p.size() == 3 && p.get(1) - p.get(0) == p.get(2) - p.get(1)) {
                special++; // exactly three copies, equally spaced
            }
        }
        return special;
    }
}
