class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        first, second = heapq.nlargest(2, nums)  # the two largest numbers
        return (first - 1) * (second - 1)
