class Solution:
    def increasingTriplet(self, nums: List[int]) -> bool:
        first = second = inf  # smallest value seen; smallest value that has a smaller value before it
        for x in nums:
            if x <= first:
                first = x
            elif x <= second:
                second = x  # x > first: a pair (first, x) exists
            else:
                return True  # x > second, and second has a smaller value before it
        return False
