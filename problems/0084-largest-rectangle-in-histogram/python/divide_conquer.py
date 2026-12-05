class Solution:
    def largestRectangleArea(self, heights: List[int]) -> int:
        best = 0
        stack = [(0, len(heights) - 1)]  # ranges still to examine (explicit stack: no recursion limit)
        while stack:
            lo, hi = stack.pop()
            if lo > hi:
                continue
            low = min(range(lo, hi + 1), key=heights.__getitem__)
            # either the rectangle spans the whole range at the lowest height, or it avoids the lowest bar
            best = max(best, heights[low] * (hi - lo + 1))
            stack.append((lo, low - 1))
            stack.append((low + 1, hi))
        return best
