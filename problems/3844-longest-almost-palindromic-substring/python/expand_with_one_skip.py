class Solution:
    def almostPalindromic(self, s: str) -> int:
        n = len(s)

        def expand(l: int, r: int):
            """Grow outwards while the ends match; returns the first pair that failed (or went past the ends)."""
            while l >= 0 and r < n and s[l] == s[r]:
                l -= 1
                r += 1
            return l, r

        best = 0
        for c in range(2 * n - 1):  # centers on letters and between letters
            l, r = expand(c // 2, (c + 1) // 2)
            if r - l - 1 >= 2:
                best = max(best, r - l - 1)  # a palindrome: drop a middle letter
            if l >= 0:
                a, b = expand(l - 1, r)  # skip s[l]
                best = max(best, b - a - 1)
            if r < n:
                a, b = expand(l, r + 1)  # skip s[r]
                best = max(best, b - a - 1)
        return best
