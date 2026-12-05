class Solution:
    def maximumTop(self, nums: List[int], k: int) -> int:
        n = len(nums)
        if n == 1:
            return -1 if k % 2 else nums[0]  # remove and put back; an odd count leaves the pile empty
        best = max(nums[: max(0, min(n, k - 1))], default=-1)  # remove k - 1, put the best one back
        if k < n:
            best = max(best, nums[k])  # remove exactly k numbers: nums[k] is on top
        return best
