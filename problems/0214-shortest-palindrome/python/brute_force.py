class Solution:
    def shortestPalindrome(self, s: str) -> str:
        n = len(s)
        rev = s[::-1]
        for keep in range(n, -1, -1):
            # s[:keep] is a palindrome exactly when it equals the last `keep` characters of rev
            if s.startswith(rev[n - keep:]):
                return rev[:n - keep] + s
        return s  # not reached: keep = 0 always matches
