class Solution:
    def minElements(self, nums: List[int], limit: int, goal: int) -> int:
        gap = abs(goal - sum(nums))
        return -(-gap // limit)  # each new number covers at most `limit`, rounded up
