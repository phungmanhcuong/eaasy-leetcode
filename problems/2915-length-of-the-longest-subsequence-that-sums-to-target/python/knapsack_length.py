class Solution:
    def lengthOfLongestSubsequence(self, nums: List[int], target: int) -> int:
        most = [0] + [-1] * target  # most numbers adding up to exactly s; -1 = impossible
        for x in nums:
            for s in range(target, x - 1, -1):  # high to low: x is used at most once
                if most[s - x] >= 0:
                    most[s] = max(most[s], most[s - x] + 1)
        return most[target]
