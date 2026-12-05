class Solution:
    def removePalindromeSub(self, s: str) -> int:
        # the whole string at once if it is a palindrome; otherwise all a's, then all b's
        return 1 if s == s[::-1] else 2
