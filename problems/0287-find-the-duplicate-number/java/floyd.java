class Solution {
    public int findDuplicate(int[] nums) {
        // follow i -> nums[i] from index 0; two indices pointing to the same value make that value a cycle entrance
        int slow = nums[0];
        int fast = nums[nums[0]];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[nums[fast]];
        }
        slow = 0; // phase 2 of problem 142: one pointer from the start, one from the meeting point
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }
}
