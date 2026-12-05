class Solution:
    def numberGame(self, nums: List[int]) -> List[int]:
        a = sorted(nums)
        for i in range(0, len(a), 2):
            a[i], a[i + 1] = a[i + 1], a[i]  # Bob's (bigger) number goes in first
        return a
