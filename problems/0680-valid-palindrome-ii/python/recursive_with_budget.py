class Solution:
    def validPalindrome(self, s: str) -> bool:
        def check(lo: int, hi: int, deletions: int) -> bool:
            """Can s[lo..hi] become a palindrome with at most `deletions` deletions?"""
            while lo < hi and s[lo] == s[hi]:  # matching ends cost nothing
                lo += 1
                hi -= 1
            if lo >= hi:
                return True
            if deletions == 0:
                return False
            return check(lo + 1, hi, deletions - 1) or check(lo, hi - 1, deletions - 1)

        return check(0, len(s) - 1, 1)
