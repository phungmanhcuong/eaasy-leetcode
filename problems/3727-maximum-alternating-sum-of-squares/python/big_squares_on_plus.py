class Solution:
    def maxAlternatingSum(self, nums: List[int]) -> int:
        sq = sorted(x * x for x in nums)
        plus = (len(sq) + 1) // 2  # spots 0, 2, 4, ... are added
        return sum(sq[len(sq) - plus:]) - sum(sq[:len(sq) - plus])  # the largest squares get the plus
