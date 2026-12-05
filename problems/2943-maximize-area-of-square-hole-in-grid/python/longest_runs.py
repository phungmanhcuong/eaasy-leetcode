class Solution:
    def maximizeSquareHoleArea(self, n: int, m: int, hBars: List[int], vBars: List[int]) -> int:
        def longest_gap(bars: List[int]) -> int:
            """Removing r bars in a row leaves a gap of r + 1."""
            b = sorted(bars)
            best = run = 1
            for i in range(1, len(b)):
                run = run + 1 if b[i] == b[i - 1] + 1 else 1
                best = max(best, run)
            return best + 1

        side = min(longest_gap(hBars), longest_gap(vBars))  # a square needs the same gap both ways
        return side * side
