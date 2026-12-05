class Solution:
    def minIncrementForUnique(self, nums: List[int]) -> int:
        moves = 0
        nxt = 0  # smallest value the current element may take
        for x in sorted(nums):
            value = max(x, nxt)
            moves += value - x
            nxt = value + 1
        return moves
