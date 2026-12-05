class Solution:
    def maxArea(self, h: int, w: int, horizontalCuts: List[int], verticalCuts: List[int]) -> int:
        def largest_gap(size: int, cuts: List[int]) -> int:
            """The biggest distance between neighbouring cuts, counting the cake's two edges as cuts."""
            c = [0] + sorted(cuts) + [size]
            return max(b - a for a, b in zip(c, c[1:]))

        return largest_gap(h, horizontalCuts) * largest_gap(w, verticalCuts) % 1_000_000_007
