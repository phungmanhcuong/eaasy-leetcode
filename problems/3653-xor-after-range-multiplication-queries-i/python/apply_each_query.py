from functools import reduce
from operator import xor


class Solution:
    def xorAfterQueries(self, nums: List[int], queries: List[List[int]]) -> int:
        mod = 10**9 + 7
        a = list(nums)
        for l, r, k, v in queries:
            for i in range(l, r + 1, k):  # every k-th index from l to r
                a[i] = a[i] * v % mod
        return reduce(xor, a, 0)
