class Solution:
    def perfectPairs(self, nums: List[int]) -> int:
        a = sorted(abs(x) for x in nums)
        count = i = 0
        for j, y in enumerate(a):
            while 2 * a[i] < y:
                i += 1  # too small to pair with y
            count += j - i  # every value from i to j - 1 works with y
        return count
