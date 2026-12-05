class Solution:
    def lexSmallest(self, s: str) -> str:
        n = len(s)
        options = [s[:k][::-1] + s[k:] for k in range(1, n + 1)]  # first k reversed
        options += [s[:n - k] + s[n - k:][::-1] for k in range(1, n + 1)]  # last k reversed
        return min(options)
