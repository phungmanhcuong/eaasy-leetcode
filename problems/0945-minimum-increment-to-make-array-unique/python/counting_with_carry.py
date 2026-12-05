class Solution:
    def minIncrementForUnique(self, nums: List[int]) -> int:
        count = [0] * (max(nums) + len(nums) + 1)  # values can be pushed at most n past the maximum
        for x in nums:
            count[x] += 1
        moves = 0
        for v in range(len(count) - 1):
            if count[v] > 1:
                extra = count[v] - 1  # all but one copy move on to v + 1
                moves += extra
                count[v + 1] += extra
        return moves
