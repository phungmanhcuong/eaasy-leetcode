class Solution:
    def minimumCost(self, m: int, n: int, horizontalCut: List[int], verticalCut: List[int]) -> int:
        h = sorted(horizontalCut)
        v = sorted(verticalCut)
        rows = cols = 1  # pieces stacked top to bottom / side by side
        total = 0
        while h or v:
            if not v or (h and h[-1] >= v[-1]):  # most expensive first
                total += h.pop() * cols  # a horizontal cut goes through every column of pieces
                rows += 1
            else:
                total += v.pop() * rows
                cols += 1
        return total
