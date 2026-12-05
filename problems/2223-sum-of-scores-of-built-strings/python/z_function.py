class Solution:
    def sumScores(self, s: str) -> int:
        n = len(s)
        z = [0] * n  # z[i]: longest common prefix of s and s[i:]
        l = r = 0
        for i in range(1, n):
            if i < r:
                z[i] = min(r - i, z[i - l])  # reuse what the window [l, r) already matched
            while i + z[i] < n and s[z[i]] == s[i + z[i]]:
                z[i] += 1
            if i + z[i] > r:
                l, r = i, i + z[i]
        return n + sum(z)  # the whole string matches itself fully
