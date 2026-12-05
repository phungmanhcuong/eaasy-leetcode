class Solution:
    def maximumCount(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        limit = 100_001
        prime = [False, False] + [True] * (limit - 2)
        for i in range(2, int(limit ** 0.5) + 1):
            if prime[i]:
                prime[i * i::i] = [False] * len(prime[i * i::i])
        size = max(1, n - 1)  # splits k = 1 .. n-1
        mx = [0] * (4 * size)
        lazy = [0] * (4 * size)

        def update(node: int, l: int, r: int, a: int, b: int, d: int) -> None:
            if b < l or r < a:
                return
            if a <= l and r <= b:
                mx[node] += d
                lazy[node] += d
                return
            mid = (l + r) // 2
            update(2 * node, l, mid, a, b, d)
            update(2 * node + 1, mid + 1, r, a, b, d)
            mx[node] = max(mx[2 * node], mx[2 * node + 1]) + lazy[node]

        where = defaultdict(list)  # prime -> its positions, sorted

        def cover(pos, d: int) -> None:
            """A prime is on both sides for splits first + 1 .. last."""
            if pos and pos[0] + 1 <= pos[-1]:
                update(1, 1, size, pos[0] + 1, pos[-1], d)

        for i, x in enumerate(nums):
            if prime[x]:
                where[x].append(i)
        for pos in where.values():
            cover(pos, 1)
        res = []
        for i, v in queries:
            old = nums[i]
            if prime[old]:
                pos = where[old]
                cover(pos, -1)  # take out the old range, change, put it back
                pos.pop(bisect_left(pos, i))
                if pos:
                    cover(pos, 1)
                else:
                    del where[old]
            nums[i] = v
            if prime[v]:
                pos = where[v]
                cover(pos, -1)
                insort(pos, i)
                cover(pos, 1)
            res.append(len(where) + (mx[1] if n >= 2 else 0))  # every prime once, plus those on both sides
        return res
