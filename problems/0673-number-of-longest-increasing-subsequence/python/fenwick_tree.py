class Solution:
    def findNumberOfLIS(self, nums: List[int]) -> int:
        rank = {v: i + 1 for i, v in enumerate(sorted(set(nums)))}  # 1-based rank of each value
        m = len(rank)
        tree = [(0, 0)] * (m + 1)  # per Fenwick node: (best length, number of subsequences with it)

        def merge(a: Tuple[int, int], b: Tuple[int, int]) -> Tuple[int, int]:
            if a[0] != b[0]:
                return max(a, b)  # the longer one wins
            return (a[0], a[1] + b[1])  # equally long: the ways add up

        def query(i: int) -> Tuple[int, int]:
            """Best (length, ways) over the ranks 1..i."""
            res = (0, 0)
            while i > 0:
                res = merge(res, tree[i])
                i -= i & -i
            return res

        for x in nums:
            length, ways = query(rank[x] - 1)  # strictly smaller values only
            item = (length + 1, max(ways, 1))  # x alone when nothing smaller precedes it
            i = rank[x]
            while i <= m:
                tree[i] = merge(tree[i], item)
                i += i & -i
        return query(m)[1]
