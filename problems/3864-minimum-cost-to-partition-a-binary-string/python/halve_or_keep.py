class Solution:
    def minCost(self, s: str, encCost: int, flatCost: int) -> int:
        ones = [0]
        for c in s:
            ones.append(ones[-1] + (c == "1"))

        def best(lo: int, hi: int) -> int:  # the segment s[lo:hi]
            length, x = hi - lo, ones[hi] - ones[lo]
            keep = flatCost if x == 0 else length * x * encCost
            if length % 2:
                return keep  # odd: cannot be split
            mid = (lo + hi) // 2
            return min(keep, best(lo, mid) + best(mid, hi))

        return best(0, len(s))
