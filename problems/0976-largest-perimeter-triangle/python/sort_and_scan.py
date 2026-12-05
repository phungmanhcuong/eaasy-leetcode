class Solution:
    def largestPerimeter(self, nums: List[int]) -> int:
        a = sorted(nums, reverse=True)
        for longest, x, y in zip(a, a[1:], a[2:]):
            if x + y > longest:  # the two largest candidates below `longest` are the best partners
                return longest + x + y
        return 0
