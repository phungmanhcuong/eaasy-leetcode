class Solution:
    def rob(self, nums: List[int]) -> int:
        prev = cur = 0  # best loot before the previous house / up to the previous house
        for money in nums:
            prev, cur = cur, max(cur, prev + money)  # skip this house, or rob it on top of prev
        return cur
