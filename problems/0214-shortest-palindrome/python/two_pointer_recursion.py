class Solution:
    def shortestPalindrome(self, s: str) -> str:
        n = len(s)
        i = 0
        for j in range(n - 1, -1, -1):
            if s[i] == s[j]:
                i += 1  # i ends at least as far as the longest palindromic prefix reaches
        if i == n:
            return s  # the whole string is a palindrome
        tail = s[i:]  # certainly not part of the palindromic prefix
        return tail[::-1] + self.shortestPalindrome(s[:i]) + tail
