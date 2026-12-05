class Solution:
    def separateSquares(self, squares: List[List[int]]) -> float:
        total = sum(l * l for _, _, l in squares)

        def below(h: float) -> float:
            return sum(min(max(h - y, 0), l) * l for _, y, l in squares)  # area under the line

        lo = min(y for _, y, _ in squares)
        hi = max(y + l for _, y, l in squares)
        for _ in range(100):  # each step halves the range
            mid = (lo + hi) / 2
            if below(mid) * 2 >= total:
                hi = mid  # at least half is below: the line can go lower
            else:
                lo = mid
        return hi
