class Solution:
    def minimumSubarrayLength(self, nums: List[int], k: int) -> int:
        best = inf
        for i in range(len(nums)):
            acc = 0
            for j in range(i, len(nums)):
                acc |= nums[j]
                if acc >= k:
                    best = min(best, j - i + 1)  # longer ones from this start are no better
                    break
        return -1 if best == inf else best
