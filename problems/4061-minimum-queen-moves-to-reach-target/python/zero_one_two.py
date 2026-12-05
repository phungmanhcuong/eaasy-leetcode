class Solution:
    def minQueenMoves(self, source: List[int], target: List[int]) -> int:
        dr, dc = abs(source[0] - target[0]), abs(source[1] - target[1])
        if dr == 0 and dc == 0:
            return 0
        if dr == 0 or dc == 0 or dr == dc:
            return 1  # same row, column or diagonal
        return 2  # e.g. along the row, then along the column
