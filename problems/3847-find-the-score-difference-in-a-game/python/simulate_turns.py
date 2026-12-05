class Solution:
    def scoreDifference(self, nums: List[int]) -> int:
        first_active, diff = True, 0
        for i, x in enumerate(nums):
            if x % 2 == 1:
                first_active = not first_active  # odd score: swap
            if i % 6 == 5:
                first_active = not first_active  # every 6th game: swap
            diff += x if first_active else -x
        return diff
