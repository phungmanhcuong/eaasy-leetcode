class Solution:
    def countOfPeaks(self, nums: List[int], queries: List[List[int]]) -> List[int]:
        n = len(nums)
        a = nums[:]
        tree = [0] * (n + 1)  # Fenwick tree over the peak marks
        peak = [False] * n

        def add(i: int, d: int) -> None:
            i += 1
            while i <= n:
                tree[i] += d
                i += i & -i

        def prefix(i: int) -> int:
            """Number of peaks at positions 0..i."""
            i += 1
            s = 0
            while i:
                s += tree[i]
                i -= i & -i
            return s

        def refresh(i: int) -> None:
            if 1 <= i < n - 1:
                now = a[i] > a[i - 1] and a[i] > a[i + 1]
                if now != peak[i]:
                    peak[i] = now
                    add(i, 1 if now else -1)

        for i in range(1, n - 1):
            refresh(i)
        res = []
        for q in queries:
            if q[0] == 1:
                l, r = q[1], q[2]
                res.append(0 if r - l < 2 else prefix(r - 1) - prefix(l))  # the range's ends never count
            else:
                a[q[1]] = q[2]
                for i in (q[1] - 1, q[1], q[1] + 1):  # only these three can change
                    refresh(i)
        return res
