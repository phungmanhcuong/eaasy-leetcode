class Solution:
    def minMoves(self, nums: List[int]) -> int:
        # each move lowers one element by 1 relative to the others: bring everything down to the minimum
        return sum(nums) - min(nums) * len(nums)
