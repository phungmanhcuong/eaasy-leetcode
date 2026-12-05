class Solution:
    def minOperations(self, nums: List[int], k: int, queries: List[List[int]]) -> List[int]:
        n = len(nums)
        q = [x // k for x in nums]  # the number of k-steps in each number
        bad = [0] * (n + 1)  # count of places where the remainder changes
        for i in range(n):
            bad[i + 1] = bad[i] + (1 if i and nums[i] % k != nums[i - 1] % k else 0)
        q_sum = [0, *accumulate(q)]
        vals = sorted(set(q))
        m = len(vals)
        left, right, cnt, sm = [0], [0], [0], [0]  # node 0 is the empty tree

        def insert(prev: int, lo: int, hi: int, pos: int) -> int:
            cur = len(cnt)
            left.append(left[prev])
            right.append(right[prev])
            cnt.append(cnt[prev] + 1)
            sm.append(sm[prev] + vals[pos])
            if lo < hi:
                mid = (lo + hi) // 2
                if pos <= mid:
                    left[cur] = insert(left[prev], lo, mid, pos)
                else:
                    right[cur] = insert(right[prev], mid + 1, hi, pos)
            return cur

        root = [0]  # root[i]: tree holding q[0 .. i-1]
        for x in q:
            root.append(insert(root[-1], 0, m - 1, bisect_left(vals, x)))

        def kth(a: int, b: int, kk: int) -> int:
            """Index of the kk-th smallest value in (version a) minus (version b)."""
            lo, hi = 0, m - 1
            while lo < hi:
                mid = (lo + hi) // 2
                in_left = cnt[left[a]] - cnt[left[b]]
                if kk <= in_left:
                    a, b, hi = left[a], left[b], mid
                else:
                    kk -= in_left
                    a, b, lo = right[a], right[b], mid + 1
            return lo

        def count_sum(a: int, b: int, pos: int):
            """(count, sum) of values with index <= pos in (version a) minus (version b)."""
            lo, hi, c, s = 0, m - 1, 0, 0
            while lo < hi:
                mid = (lo + hi) // 2
                if pos <= mid:
                    a, b, hi = left[a], left[b], mid
                else:
                    c += cnt[left[a]] - cnt[left[b]]  # the whole left half counts
                    s += sm[left[a]] - sm[left[b]]
                    a, b, lo = right[a], right[b], mid + 1
            return c + cnt[a] - cnt[b], s + sm[a] - sm[b]

        res = []
        for l, r in queries:
            if bad[r + 1] - bad[l + 1] > 0:
                res.append(-1)  # two remainders differ: steps of k can never meet
                continue
            length = r - l + 1
            med_idx = kth(root[r + 1], root[l], (length + 1) // 2)  # the median q
            med = vals[med_idx]
            c, s = count_sum(root[r + 1], root[l], med_idx)  # values <= median
            total = q_sum[r + 1] - q_sum[l]
            res.append(med * c - s + (total - s) - med * (length - c))
        return res
