class Solution:
    def stoneGameIII(self, stoneValue: List[int]) -> str:
        n = len(stoneValue)
        best = [0] * (n + 1)  # best[i]: (player to move) - (other player) from stone i on
        for i in range(n - 1, -1, -1):
            took, best[i] = 0, -inf
            for k in range(1, 4):
                if i + k > n:
                    break
                took += stoneValue[i + k - 1]
                best[i] = max(best[i], took - best[i + k])  # then the opponent is to move
        return "Alice" if best[0] > 0 else "Bob" if best[0] < 0 else "Tie"
