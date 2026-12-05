class Solution:
    def arrayNesting(self, nums: List[int]) -> int:
        seen = [False] * len(nums)
        best = 0
        for start in range(len(nums)):
            length = 0
            i = start
            while not seen[i]:  # walk the cycle that contains `start`
                seen[i] = True
                i = nums[i]
                length += 1
            best = max(best, length)  # 0 if the cycle was walked before
        return best
