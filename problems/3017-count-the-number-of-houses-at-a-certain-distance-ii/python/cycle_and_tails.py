class Solution:
    def countOfPairs(self, n: int, x: int, y: int) -> List[int]:
        diff = [0] * (n + 2)  # diff[d]: add to every distance from d on (prefix sums at the end)

        def add_range(lo: int, hi: int, many: int) -> None:
            if lo <= hi:
                diff[lo] += many
                diff[min(hi, n) + 1] -= many

        def add_line(m: int) -> None:
            """All pairs on a straight line of m houses: (m - d) pairs at distance d."""
            for d in range(1, m):
                add_range(d, d, m - d)

        x, y = min(x, y), max(x, y)
        if y - x <= 1:
            add_line(n)  # the extra road does not help: a plain street
        else:
            a, b, length = x - 1, n - y, y - x + 1  # left tail, right tail, cycle
            add_line(a)  # pairs inside the left tail
            add_line(b)  # pairs inside the right tail
            for d in range(1, length // 2 + 1):  # pairs inside the cycle
                add_range(d, d, length // 2 if 2 * d == length else length)
            for q in range(length // 2 + 1):  # from x, how many cycle houses are q steps away
                many = 1 if q == 0 or 2 * q == length else 2
                add_range(q + 1, q + a, many)  # left tail house p steps from x: distance p + q
                add_range(q + 1, q + b, many)  # right tail, measured from y
            for p in range(1, a + 1):  # left tail to right tail: p + 1 + r
                add_range(p + 2, p + 1 + b, 1)
        res, run = [], 0
        for d in range(1, n + 1):
            run += diff[d]
            res.append(2 * run)  # ordered pairs
        return res
