class Solution:
    def popcountDepth(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        tree = [[0] * (n + 1) for _ in range(6)]  # tree[d]: Fenwick tree of positions with depth d

        def depth(x: int) -> int:
            d = 0
            while x != 1:
                x = bin(x).count("1")
                d += 1
            return min(d, 5)  # larger depths are never asked about

        def add(d: int, i: int, v: int) -> None:
            i += 1
            while i <= n:
                tree[d][i] += v
                i += i & -i

        def count(d: int, i: int) -> int:  # positions 0 .. i
            s, i = 0, i + 1
            while i > 0:
                s += tree[d][i]
                i -= i & -i
            return s

        depth_at = [depth(x) for x in nums]
        for i, d in enumerate(depth_at):
            add(d, i, 1)
        res = []
        for q in queries:
            if q[0] == 1:
                _, l, r, k = q
                res.append(0 if k > 5 else count(k, r) - count(k, l - 1))
            else:
                _, i, val = q
                add(depth_at[i], i, -1)  # move position i to its new depth
                depth_at[i] = depth(val)
                add(depth_at[i], i, 1)
        return res
