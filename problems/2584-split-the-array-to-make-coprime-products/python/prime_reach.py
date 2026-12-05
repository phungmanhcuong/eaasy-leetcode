class Solution:
    def findValidSplit(self, nums: List[int]) -> int:
        last = {}  # prime -> the last index where it appears
        primes_at = []
        for i, x in enumerate(nums):
            ps, p = [], 2
            while p * p <= x:
                if x % p == 0:
                    ps.append(p)
                    while x % p == 0:
                        x //= p
                p += 1
            if x > 1:
                ps.append(x)
            for q in ps:
                last[q] = i
            primes_at.append(ps)
        reach = 0  # the left part must reach at least here to hold every prime it has
        for i in range(len(nums) - 1):
            for q in primes_at[i]:
                reach = max(reach, last[q])
            if reach == i:
                return i  # no prime crosses this cut
        return -1
