class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        a = sorted((abs(x) for x in nums), reverse=True)
        return a[0] * a[1] * 100_000  # the replaced number is +100000 or -100000
