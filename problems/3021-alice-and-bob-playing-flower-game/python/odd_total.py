class Solution:
    def flowerGame(self, n: int, m: int) -> int:
        return n * m // 2  # pairs (x, y) with x + y odd
