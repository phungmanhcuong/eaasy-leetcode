class Solution:
    def palindromePartition(self, s: str, k: int) -> int:
        n = len(s)
        cost = [[0] * n for _ in range(n)]  # cost[i][j]: changes that turn s[i..j] into a palindrome
        for length in range(2, n + 1):
            for i in range(n - length + 1):
                j = i + length - 1
                cost[i][j] = (cost[i + 1][j - 1] if length > 2 else 0) + (s[i] != s[j])
        best = [[inf] * (n + 1) for _ in range(k + 1)]  # best[p][i]: fewest changes to cut s[:i] into p parts
        best[0][0] = 0
        for p in range(1, k + 1):
            for i in range(p, n + 1):
                # the last part is s[j:i]
                best[p][i] = min(best[p - 1][j] + cost[j][i - 1] for j in range(p - 1, i))
        return best[k][n]
