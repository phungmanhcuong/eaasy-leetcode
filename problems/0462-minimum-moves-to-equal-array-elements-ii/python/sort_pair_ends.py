class Solution:
    def minMoves2(self, nums: List[int]) -> int:
        a = sorted(nums)
        # the smallest and the largest must meet somewhere between them: together they need (largest - smallest)
        return sum(a[-1 - i] - a[i] for i in range(len(a) // 2))
