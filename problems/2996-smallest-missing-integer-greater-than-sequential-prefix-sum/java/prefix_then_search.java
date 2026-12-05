class Solution {
    public int missingInteger(int[] nums) {
        int sum = nums[0];
        for (int i = 1; i < nums.length && nums[i] == nums[i - 1] + 1; i++) {
            sum += nums[i]; // the prefix that goes up by 1
        }
        Set<Integer> have = new HashSet<>();
        for (int x : nums) {
            have.add(x);
        }
        while (have.contains(sum)) {
            sum++;
        }
        return sum;
    }
}
