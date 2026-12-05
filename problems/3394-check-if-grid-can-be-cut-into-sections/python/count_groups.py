class Solution:
    def checkValidCuts(self, n: int, rectangles: List[List[int]]) -> bool:
        def groups(axis: int) -> int:
            """Number of merged groups after projecting every rectangle onto one axis."""
            count, end = 0, -inf
            for start, stop in sorted((r[axis], r[axis + 2]) for r in rectangles):
                if start >= end:
                    count += 1  # a gap (or touching edge): a cut fits here
                end = max(end, stop)
            return count

        return groups(0) >= 3 or groups(1) >= 3  # x axis or y axis
