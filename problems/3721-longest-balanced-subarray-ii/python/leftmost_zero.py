class Solution:
    def longestBalanced(self, nums: List[int]) -> int:
        n = len(nums)
        mn, mx, lazy = [0] * (4 * n), [0] * (4 * n), [0] * (4 * n)

        def push(node: int) -> None:
            for c in (2 * node, 2 * node + 1):
                mn[c] += lazy[node]
                mx[c] += lazy[node]
                lazy[c] += lazy[node]
            lazy[node] = 0

        def add(node: int, lo: int, hi: int, a: int, b: int, d: int) -> None:
            if b < lo or hi < a:
                return
            if a <= lo and hi <= b:
                mn[node] += d
                mx[node] += d
                lazy[node] += d
                return
            push(node)
            mid = (lo + hi) // 2
            add(2 * node, lo, mid, a, b, d)
            add(2 * node + 1, mid + 1, hi, a, b, d)
            mn[node] = min(mn[2 * node], mn[2 * node + 1])
            mx[node] = max(mx[2 * node], mx[2 * node + 1])

        def leftmost_zero(node: int, lo: int, hi: int, r: int) -> int:
            """Leftmost start in [0, r] with value 0 (values of neighbours differ by at most 1)."""
            if lo > r or mn[node] > 0 or mx[node] < 0:
                return -1  # no 0 here: the values skip no number, so 0 lies between min and max
            if lo == hi:
                return lo
            push(node)
            mid = (lo + hi) // 2
            left = leftmost_zero(2 * node, lo, mid, r)
            return left if left != -1 else leftmost_zero(2 * node + 1, mid + 1, hi, r)

        last, best = {}, 0  # last: previous position of each value
        for r, x in enumerate(nums):
            p = last.get(x, -1)
            add(1, 0, n - 1, p + 1, r, 1 if x % 2 else -1)  # new for every start after its previous copy
            last[x] = r
            l = leftmost_zero(1, 0, n - 1, r)
            if l != -1:
                best = max(best, r - l + 1)
        return best
