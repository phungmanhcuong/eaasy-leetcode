class Solution:
    def countOfPeaks(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        size = 1
        while size < n:
            size *= 2
        empty = (-1, -1, 0, 0)  # (first peak, last peak, sum of gaps, sum of gap * k) for peaks after the first
        tree = [empty] * (2 * size)

        def merge(a, b):  # a covers positions before b
            if a[0] < 0:
                return b
            if b[0] < 0:
                return a
            gap = b[0] - a[1]  # b's first peak now has a's last peak before it
            return (a[0], b[1], a[2] + b[2] + gap, a[3] + b[3] + gap * b[0])

        def is_peak(k: int) -> bool:
            return nums[k] > nums[k - 1] and nums[k] > nums[k + 1]

        def set_leaf(k: int) -> None:
            p = size + k
            tree[p] = (k, k, 0, 0) if is_peak(k) else empty
            p //= 2
            while p:
                tree[p] = merge(tree[2 * p], tree[2 * p + 1])
                p //= 2

        for k in range(1, n - 1):
            tree[size + k] = (k, k, 0, 0) if is_peak(k) else empty
        for p in range(size - 1, 0, -1):
            tree[p] = merge(tree[2 * p], tree[2 * p + 1])

        def query(lo: int, hi: int):
            left = right = empty
            if lo > hi:
                return empty
            lo += size
            hi += size + 1
            while lo < hi:
                if lo & 1:
                    left = merge(left, tree[lo])
                    lo += 1
                if hi & 1:
                    hi -= 1
                    right = merge(tree[hi], right)
                lo //= 2
                hi //= 2
            return merge(left, right)

        res = []
        for q in queries:
            if q[0] == 2:
                nums[q[1]] = q[2]
                for k in range(q[1] - 1, q[1] + 2):  # only these can change
                    if 1 <= k <= n - 2:
                        set_leaf(k)
            else:
                l, r = q[1], q[2]
                f, _, gaps, gaps_k = query(l + 1, r - 1)  # peaks strictly inside [l, r]
                res.append(0 if f < 0 else (f - l) * (r - f) + r * gaps - gaps_k)  # sum of (k - prev) * (r - k)
        return res
