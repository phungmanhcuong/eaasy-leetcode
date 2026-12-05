class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        Set<Integer> inWindow = new HashSet<>();
        int left = 0;
        int sum = 0;
        int best = 0;
        for (int x : nums) {
            while (inWindow.contains(x)) { // x is already inside: shrink until it leaves
                inWindow.remove(nums[left]);
                sum -= nums[left++];
            }
            inWindow.add(x);
            sum += x;
            best = Math.max(best, sum);
        }
        return best;
    }
}
