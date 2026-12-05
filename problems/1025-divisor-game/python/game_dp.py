class Solution:
    def divisorGame(self, n: int) -> bool:
        wins = [False] * (n + 1)  # wins[m]: the player to move with number m wins
        for m in range(2, n + 1):
            # a move subtracts a proper divisor x; it wins if the opponent's position m - x is lost
            wins[m] = any(m % x == 0 and not wins[m - x] for x in range(1, m // 2 + 1))
        return wins[n]
