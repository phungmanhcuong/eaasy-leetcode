class Solution:
    def largestPerimeter(self, nums: List[int]) -> int:
        best = -1
        total = 0  # sum of the sides before x
        for i, x in enumerate(sorted(nums)):
            if i >= 2 and x < total:  # the longest side is shorter than the others together
                best = total + x
            total += x
        return best
