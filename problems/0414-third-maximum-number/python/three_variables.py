class Solution:
    def thirdMax(self, nums: List[int]) -> int:
        first = second = third = None  # the three largest distinct values so far (None: not found yet)
        for x in nums:
            if x in (first, second, third):
                continue  # a duplicate does not count
            if first is None or x > first:
                first, second, third = x, first, second
            elif second is None or x > second:
                second, third = x, second
            elif third is None or x > third:
                third = x
        return third if third is not None else first
