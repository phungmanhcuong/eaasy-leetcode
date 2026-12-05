class Solution:
    def maxArea(self, coords: List[List[int]]) -> int:
        def best_with_flat_side(along: int) -> int:
            """Twice the largest area with a side on a line where coordinate `along` is constant."""
            across = 1 - along
            lo, hi = {}, {}  # line -> smallest / largest position on it
            for p in coords:
                line, pos = p[along], p[across]
                lo[line] = min(lo.get(line, pos), pos)
                hi[line] = max(hi.get(line, pos), pos)
            low_line, high_line = min(lo), max(lo)
            return max((hi[line] - lo[line]) * max(line - low_line, high_line - line) for line in lo)  # base * height

        best = max(best_with_flat_side(1), best_with_flat_side(0))
        return best if best else -1
