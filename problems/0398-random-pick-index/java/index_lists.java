class Solution {
    private final Map<Integer, List<Integer>> indices = new HashMap<>(); // value -> every index where it occurs
    private final Random random = new Random();

    public Solution(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            indices.computeIfAbsent(nums[i], k -> new ArrayList<>()).add(i);
        }
    }

    public int pick(int target) {
        List<Integer> list = indices.get(target);
        return list.get(random.nextInt(list.size()));
    }
}
