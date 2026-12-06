class Solution:
    def rangeWeightedSum(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        plain, weighted = [0] * (n + 1), [0] * (n + 1)  # Fenwick trees of nums[j] and j * nums[j]

        def add(j: int, delta: int) -> None:
            i = j + 1
            while i <= n:
                plain[i] += delta
                weighted[i] += delta * j
                i += i & -i

        def total(t, j: int) -> int:  # positions 0 .. j
            s, i = 0, j + 1
            while i > 0:
                s += t[i]
                i -= i & -i
            return s

        cur = nums[:]
        for j, x in enumerate(cur):
            add(j, x)
        res = []
        for kind, a, b in queries:
            if kind == 1:
                add(a, b - cur[a])  # add the change
                cur[a] = b
            else:
                s = total(plain, b) - total(plain, a - 1)
                ws = total(weighted, b) - total(weighted, a - 1)
                res.append(ws - (a - 1) * s)  # weight of j is j - a + 1
        return res
