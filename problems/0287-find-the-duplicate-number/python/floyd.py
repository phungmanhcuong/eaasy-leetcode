class Solution:
    def findDuplicate(self, nums: List[int]) -> int:
        # follow i -> nums[i] from index 0; two indices pointing to the same value make that value a cycle entrance
        slow, fast = nums[0], nums[nums[0]]
        while slow != fast:
            slow = nums[slow]
            fast = nums[nums[fast]]
        slow = 0  # phase 2 of problem 142: one pointer from the start, one from the meeting point
        while slow != fast:
            slow = nums[slow]
            fast = nums[fast]
        return slow
