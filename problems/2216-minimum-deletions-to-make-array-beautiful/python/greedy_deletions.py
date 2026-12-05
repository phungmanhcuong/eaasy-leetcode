class Solution:
    def minDeletion(self, nums: List[int]) -> int:
        n, deleted = len(nums), 0
        for i in range(n - 1):
            if (i - deleted) % 2 == 0 and nums[i] == nums[i + 1]:  # its index after the deletions so far
                deleted += 1  # it would equal its partner: delete it
        if (n - deleted) % 2:
            deleted += 1  # the final length must be even
        return deleted
