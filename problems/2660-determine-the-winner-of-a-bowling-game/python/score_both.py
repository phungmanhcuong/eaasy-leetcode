class Solution:
    def isWinner(self, player1: List[int], player2: List[int]) -> int:
        def score(p: List[int]) -> int:
            total = 0
            for i, x in enumerate(p):
                bonus = (i >= 1 and p[i - 1] == 10) or (i >= 2 and p[i - 2] == 10)
                total += 2 * x if bonus else x  # a strike in the last two turns doubles this one
            return total

        a, b = score(player1), score(player2)
        return 1 if a > b else 2 if b > a else 0
