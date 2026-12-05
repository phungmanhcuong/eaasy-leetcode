class Solution:
    def minZeroArray(self, nums: List[int], queries: List[List[int]]) -> int:
        n = len(nums)
        diff = [0] * (n + 1)
        cur = used = 0  # cur: how much the used queries can lower index i
        for i, x in enumerate(nums):
            cur += diff[i]
            while cur < x:  # not enough: take the next query
                if used == len(queries):
                    return -1
                l, r, v = queries[used]
                used += 1
                if r < i:
                    continue  # it only covers indexes we already passed
                if l <= i:
                    cur += v  # it covers i right now
                else:
                    diff[l] += v  # it starts later
                diff[r + 1] -= v
        return used
