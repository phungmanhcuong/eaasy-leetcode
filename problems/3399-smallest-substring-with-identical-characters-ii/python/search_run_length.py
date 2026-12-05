class Solution:
    def minLength(self, s: str, numOps: int) -> int:
        n = len(s)
        runs = [len(list(g)) for _, g in groupby(s)]

        def flips_needed(length: int) -> int:
            """Fewest flips so that no run is longer than length."""
            if length == 1:  # the string must alternate: 0101... or 1010...
                diff = sum(1 for i, c in enumerate(s) if int(c) != i % 2)
                return min(diff, n - diff)
            return sum(m // (length + 1) for m in runs)  # flip every (length + 1)-th character

        lo, hi = 1, n
        while lo < hi:
            mid = (lo + hi) // 2
            if flips_needed(mid) <= numOps:
                hi = mid
            else:
                lo = mid + 1
        return lo
