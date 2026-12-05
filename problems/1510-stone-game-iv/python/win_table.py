class Solution:
    def winnerSquareGame(self, n: int) -> bool:
        win = [False] * (n + 1)  # win[i]: the player to move with i stones left wins
        for i in range(1, n + 1):
            j = 1
            while j * j <= i:
                if not win[i - j * j]:
                    win[i] = True  # this move leaves the opponent in a losing position
                    break
                j += 1
        return win[n]
