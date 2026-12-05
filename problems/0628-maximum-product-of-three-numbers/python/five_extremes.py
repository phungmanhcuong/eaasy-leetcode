class Solution:
    def maximumProduct(self, nums: List[int]) -> int:
        max1 = max2 = max3 = -inf  # the three largest
        min1 = min2 = inf  # the two smallest
        for x in nums:
            if x > max1:
                max1, max2, max3 = x, max1, max2
            elif x > max2:
                max2, max3 = x, max2
            elif x > max3:
                max3 = x
            if x < min1:
                min1, min2 = x, min1
            elif x < min2:
                min2 = x
        # three largest, or the two most negative (a positive product) times the largest
        return max(max1 * max2 * max3, min1 * min2 * max1)
