class Solution:
    def maxPalindromes(self, s: str, k: int) -> int:
        n, count, i = len(s), 0, 0
        while i + k <= n:
            if s[i : i + k] == s[i : i + k][::-1]:
                count, i = count + 1, i + k  # take it: it ends as early as possible
            elif i + k + 1 <= n and s[i : i + k + 1] == s[i : i + k + 1][::-1]:
                count, i = count + 1, i + k + 1
            else:
                i += 1
        return count
