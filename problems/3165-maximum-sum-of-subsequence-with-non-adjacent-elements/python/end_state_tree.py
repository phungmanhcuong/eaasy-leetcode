class Solution:
    def maximumSumSubsequence(self, nums: List[int], queries: List[List[int]]) -> int:
        n = len(nums)
        tree = [[0, 0, 0, 0] for _ in range(4 * n)]  # index: (left free ? 2 : 0) + (right free ? 1 : 0)

        def leaf(node: int, v: int) -> None:
            tree[node] = [0, 0, 0, max(0, v)]

        def pull(node: int) -> None:
            l, r = tree[2 * node], tree[2 * node + 1]
            # the inner ends meet: at most one of them may be taken
            tree[node] = [max(l[a * 2] + r[2 + b], l[a * 2 + 1] + r[b]) for a in range(2) for b in range(2)]

        def build(node: int, lo: int, hi: int) -> None:
            if lo == hi:
                leaf(node, nums[lo])
                return
            mid = (lo + hi) // 2
            build(2 * node, lo, mid)
            build(2 * node + 1, mid + 1, hi)
            pull(node)

        def update(node: int, lo: int, hi: int, pos: int, v: int) -> None:
            if lo == hi:
                leaf(node, v)
                return
            mid = (lo + hi) // 2
            if pos <= mid:
                update(2 * node, lo, mid, pos, v)
            else:
                update(2 * node + 1, mid + 1, hi, pos, v)
            pull(node)

        build(1, 0, n - 1)
        total = 0
        for pos, v in queries:
            update(1, 0, n - 1, pos, v)
            total = (total + tree[1][3]) % 1_000_000_007  # best with no restriction at the ends
        return total
