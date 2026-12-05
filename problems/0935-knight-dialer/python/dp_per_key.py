class Solution:
    def knightDialer(self, n: int) -> int:
        moves = ((4, 6), (6, 8), (7, 9), (4, 8), (0, 3, 9), (), (0, 1, 7), (2, 6), (1, 3), (2, 4))
        mod = 1_000_000_007
        ways = [1] * 10  # ways[d]: numbers of the current length whose last digit is d
        for _ in range(n - 1):
            # a number ending on d is a shorter number ending on a key that reaches d (moves are symmetric)
            ways = [sum(ways[src] for src in moves[d]) % mod for d in range(10)]
        return sum(ways) % mod
