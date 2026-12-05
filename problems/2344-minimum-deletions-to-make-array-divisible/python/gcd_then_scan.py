class Solution:
    def minOperations(self, nums: List[int], numsDivide: List[int]) -> int:
        g = reduce(gcd, numsDivide)  # a divisor of all of them = a divisor of their gcd
        for i, x in enumerate(sorted(nums)):
            if g % x == 0:
                return i  # delete everything smaller
        return -1
