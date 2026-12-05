class Solution:
    def strangePrinter(self, s: str) -> int:
        n = len(s)
        turns = [[0] * (n + 1) for _ in range(n + 1)]  # turns[i][j]: fewest turns for s[i..j]; 0 when empty
        for i in range(n - 1, -1, -1):
            for j in range(i, n):
                best = 1 + (turns[i + 1][j] if i + 1 <= j else 0)  # s[i] gets a turn of its own
                for k in range(i + 1, j + 1):
                    if s[k] == s[i]:
                        # the turn that prints s[k] is stretched back to i: s[i] is free
                        inside = turns[i + 1][k - 1] if i + 1 <= k - 1 else 0
                        best = min(best, inside + turns[k][j])
                turns[i][j] = best
        return turns[0][n - 1]
