class Solution:
    def fallingSquares(self, positions: List[List[int]]) -> List[int]:
        tops = []  # (left, right, height of the top side) of the squares that have landed
        res = []
        best = 0
        for left, side in positions:
            right = left + side  # the square covers [left, right)
            # it rests on the highest earlier square whose interval overlaps (touching sides do not count)
            base = max((h for l, r, h in tops if l < right and left < r), default=0)
            tops.append((left, right, base + side))
            best = max(best, base + side)
            res.append(best)
        return res
