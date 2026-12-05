class Solution:
    def maxMatrixSum(self, matrix: List[List[int]]) -> int:
        values = [v for row in matrix for v in row]
        total = sum(abs(v) for v in values)
        negatives = sum(v < 0 for v in values)
        # minus signs can be moved and cancelled in pairs; an odd one out sits on the smallest value
        return total if negatives % 2 == 0 else total - 2 * min(abs(v) for v in values)
