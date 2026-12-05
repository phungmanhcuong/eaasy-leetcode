class Solution:
    def resultArray(self, nums: List[int], k: int, queries: List[List[int]]) -> List[int]:
        n = len(nums)
        size = 1
        while size < n:
            size *= 2
        # each node: (product of its range mod k, counts of prefixes by product mod k)
        empty = (1 % k, (0,) * k)
        tree = [empty] * (2 * size)

        def leaf(v: int):
            c = [0] * k
            c[v % k] = 1
            return (v % k, tuple(c))

        def combine(a, b):
            pa, ca = a
            pb, cb = b
            c = list(ca)
            for x, cnt in enumerate(cb):
                c[pa * x % k] += cnt  # a prefix reaching into the right part
            return (pa * pb % k, tuple(c))

        for i, v in enumerate(nums):
            tree[size + i] = leaf(v)
        for i in range(size - 1, 0, -1):
            tree[i] = combine(tree[2 * i], tree[2 * i + 1])
        res = []
        for index, value, start, x in queries:
            p = index + size
            tree[p] = leaf(value)  # update first
            p //= 2
            while p:
                tree[p] = combine(tree[2 * p], tree[2 * p + 1])
                p //= 2
            left, right = empty, empty
            l, r = start + size, n + size
            while l < r:
                if l & 1:
                    left = combine(left, tree[l])
                    l += 1
                if r & 1:
                    r -= 1
                    right = combine(tree[r], right)
                l //= 2
                r //= 2
            res.append(combine(left, right)[1][x])  # prefixes of nums[start ..] with remainder x
        return res
