class Solution:
    def longestBalanced(self, nums: List[int]) -> int:
        best = 0
        for i in range(len(nums)):
            evens, odds = set(), set()
            for j in range(i, len(nums)):
                (odds if nums[j] % 2 else evens).add(nums[j])
                if len(evens) == len(odds):  # as many different evens as odds
                    best = max(best, j - i + 1)
        return best
