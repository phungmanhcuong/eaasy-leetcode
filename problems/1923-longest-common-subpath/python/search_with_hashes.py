class Solution:
    def longestCommonSubpath(self, n: int, paths: List[List[int]]) -> int:
        m1, m2, b1, b2 = 1_000_000_007, 998_244_353, 100_003, 100_019

        def shared(length: int) -> bool:
            """Is there a window of this length in every path? (two hashes make mistakes unlikely)"""
            p1, p2 = pow(b1, length, m1), pow(b2, length, m2)
            common = None
            for path in paths:
                here = set()
                h1 = h2 = 0
                for i, city in enumerate(path):
                    h1 = (h1 * b1 + city + 1) % m1  # add the new city
                    h2 = (h2 * b2 + city + 1) % m2
                    if i >= length:  # remove the city that left the window
                        h1 = (h1 - (path[i - length] + 1) * p1) % m1
                        h2 = (h2 - (path[i - length] + 1) * p2) % m2
                    if i >= length - 1 and (common is None or (h1, h2) in common):
                        here.add((h1, h2))
                common = here  # keep only windows seen in every path so far
                if not common:
                    return False
            return True

        lo, hi = 0, min(len(p) for p in paths)
        while lo < hi:  # the longest length that all paths share
            mid = (lo + hi + 1) // 2
            if shared(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo
