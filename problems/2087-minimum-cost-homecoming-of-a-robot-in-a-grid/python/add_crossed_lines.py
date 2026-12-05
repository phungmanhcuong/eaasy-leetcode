class Solution:
    def minCost(self, startPos: List[int], homePos: List[int], rowCosts: List[int], colCosts: List[int]) -> int:
        (r1, c1), (r2, c2) = startPos, homePos
        rows = range(r1 + 1, r2 + 1) if r2 > r1 else range(r2, r1)  # rows moved into (not the start row)
        cols = range(c1 + 1, c2 + 1) if c2 > c1 else range(c2, c1)
        return sum(rowCosts[r] for r in rows) + sum(colCosts[c] for c in cols)
