class Solution:
    def areaOfMaxDiagonal(self, dimensions: List[List[int]]) -> int:
        # longest diagonal first (squared, so no square roots), then the larger area
        return max((l * l + w * w, l * w) for l, w in dimensions)[1]
