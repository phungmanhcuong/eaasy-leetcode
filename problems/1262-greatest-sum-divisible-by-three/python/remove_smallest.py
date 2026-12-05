class Solution:
    def maxSumDivThree(self, nums: List[int]) -> int:
        total = sum(nums)
        r = total % 3
        if r == 0:
            return total
        same = sorted(x for x in nums if x % 3 == r)  # drop one of these
        other = sorted(x for x in nums if x % 3 == 3 - r)  # or two of these
        options = []
        if same:
            options.append(same[0])
        if len(other) >= 2:
            options.append(other[0] + other[1])
        return total - min(options) if options else 0
