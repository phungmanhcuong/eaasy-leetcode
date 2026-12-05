class Solution:
    def maxEqualRowsAfterFlips(self, matrix: List[List[int]]) -> int:
        # a row and its complement get the same pattern (starting with 0)
        patterns = Counter(tuple(x ^ row[0] for x in row) for row in matrix)
        return max(patterns.values())
