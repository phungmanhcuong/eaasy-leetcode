from functools import reduce
from operator import xor


class Solution:
    def xorAfterQueries(self, nums: List[int], queries: List[List[int]]) -> int:
        mod = 10**9 + 7
        n = len(nums)
        a = list(nums)
        limit = max(1, int(n ** 0.5))  # steps below this are "small"
        small = defaultdict(list)
        for l, r, k, v in queries:
            if k >= limit:
                for i in range(l, r + 1, k):  # few indexes: apply directly
                    a[i] = a[i] * v % mod
            else:
                small[k].append((l, r, v))
        for k, qs in small.items():
            mark = [1] * n
            for l, r, v in qs:
                mark[l] = mark[l] * v % mod  # the run starts here
                stop = l + ((r - l) // k + 1) * k  # first index past the run
                if stop < n:
                    mark[stop] = mark[stop] * pow(v, mod - 2, mod) % mod  # and ends here
            for i in range(n):
                if i >= k:
                    mark[i] = mark[i] * mark[i - k] % mod  # carry along every k-th position
                a[i] = a[i] * mark[i] % mod
        return reduce(xor, a, 0)
