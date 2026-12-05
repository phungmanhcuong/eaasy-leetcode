class Solution:
    def minArraySum(self, nums: List[int]) -> int:
        top = max(nums)
        best = [0] * (top + 1)  # smallest present value dividing m (0 = none yet)
        for d in sorted(set(nums)):  # increasing, so the first value stamped is the smallest
            for m in range(d, top + 1, d):
                if best[m] == 0:
                    best[m] = d
        return sum(best[x] for x in nums)
