class Solution:
    def maxTotalValue(self, value: List[int], decay: List[int], m: int) -> int:
        def count(t: int) -> int:  # how many gains are >= t
            return sum((v - t) // d + 1 for v, d in zip(value, decay) if v >= t)

        def sum_at_least(t: int) -> int:  # the sum of all gains >= t
            s = 0
            for v, d in zip(value, decay):
                if v >= t:
                    c = (v - t) // d + 1  # gains v, v - d, ..., v - (c - 1) d
                    s += c * v - d * c * (c - 1) // 2
            return s

        if count(1) <= m:
            return sum_at_least(1) % (10**9 + 7)  # every positive gain fits
        lo, hi = 1, max(value)
        while lo < hi:  # largest t with at least m gains >= t
            mid = (lo + hi + 1) // 2
            if count(mid) >= m:
                lo = mid
            else:
                hi = mid - 1
        above = count(lo + 1)  # fewer than m gains are bigger than lo
        return (sum_at_least(lo + 1) + (m - above) * lo) % (10**9 + 7)  # the rest are worth exactly lo
