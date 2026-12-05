class Solution:
    def rotateElements(self, nums: List[int], k: int) -> List[int]:
        pos = [i for i, x in enumerate(nums) if x >= 0]  # where the non-negative numbers sit
        res = nums[:]
        for t, p in enumerate(pos):
            res[p] = nums[pos[(t + k) % len(pos)]]  # rotated left by k
        return res
