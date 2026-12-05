class Solution:
    def isScramble(self, s1: str, s2: str) -> bool:
        n = len(s1)
        # ok[length][i][j]: s2[j:j+length] is a scramble of s1[i:i+length]
        ok = [[[False] * n for _ in range(n)] for _ in range(n + 1)]
        for i in range(n):
            for j in range(n):
                ok[1][i][j] = s1[i] == s2[j]
        for length in range(2, n + 1):
            for i in range(n - length + 1):
                for j in range(n - length + 1):
                    for k in range(1, length):
                        if (ok[k][i][j] and ok[length - k][i + k][j + k]) or (
                            ok[k][i][j + length - k] and ok[length - k][i + k][j]
                        ):
                            ok[length][i][j] = True
                            break
        return ok[n][0][0]
