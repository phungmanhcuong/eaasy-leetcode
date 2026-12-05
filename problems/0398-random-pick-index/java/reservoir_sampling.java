class Solution {
    private final int[] nums;
    private final Random random = new Random();

    public Solution(int[] nums) {
        this.nums = nums;
    }

    public int pick(int target) {
        int chosen = -1;
        int seen = 0; // occurrences of target met so far
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                seen++;
                if (random.nextInt(seen) == 0) { // probability 1 / seen
                    chosen = i;
                }
            }
        }
        return chosen;
    }
}
