class Solution:
    def maxScore(self, nums: List[int]) -> int:
        total = score = 0
        for x in sorted(nums, reverse=True):  # largest first
            total += x
            if total <= 0:
                break  # sums only shrink from here
            score += 1
        return score
