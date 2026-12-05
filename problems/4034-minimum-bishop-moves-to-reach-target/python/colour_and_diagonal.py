class Solution:
    def minBishopMoves(self, source: List[int], target: List[int]) -> int:
        dr, dc = abs(source[0] - target[0]), abs(source[1] - target[1])
        if (dr + dc) % 2:
            return -1  # different colours
        return 1 if dr == dc else 2  # same diagonal, or through a square both diagonals reach
