class Solution:
    def countValidSubsets(self, parent: List[int], nums: List[int], k: int) -> int:
        mod = 10**9 + 7
        n = len(parent)
        skip = [[1] + [0] * (k - 1) for _ in range(n)]  # subsets of the subtree without the node (empty set counted)
        take = [[0] * k for _ in range(n)]  # subsets of the subtree with the node
        for v in range(n):
            take[v][nums[v] % k] = 1

        def combine(a, b):
            res = [0] * k
            for x, ax in enumerate(a):
                if ax:
                    for y, by in enumerate(b):
                        if by:
                            res[(x + y) % k] = (res[(x + y) % k] + ax * by) % mod
            return res

        for v in range(n - 1, 0, -1):  # children have larger labels, so they are finished first
            p = parent[v]
            both = [(s + t) % mod for s, t in zip(skip[v], take[v])]
            skip[p] = combine(skip[p], both)  # parent skipped: the child may do anything
            take[p] = combine(take[p], skip[v])  # parent taken: the child must be skipped
        return (skip[0][0] + take[0][0] - 1) % mod  # drop the empty set
